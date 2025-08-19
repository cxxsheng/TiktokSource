package com.ss.android.ugc.aweme.discover.ui;

import X.InterfaceC1163690gHM;
import X.InterfaceC1176160gbT;
import X.InterfaceC897950Z4k;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.keyword.ISearchKeywordContract$IKeywordPresenter;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.newhubble.model.SearchData;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public abstract class SearchBaseFragment extends AmeBaseFragment implements InterfaceC1176160gbT, LazyFragmentPagerAdapter.Laziable, InterfaceC1163690gHM, InterfaceC897950Z4k {
    public static final /* synthetic */ int n = 0;
    public SearchResultParam c;
    public SearchResultParam d;
    public int f;
    public int l;
    public String e = "";
    public String g = "";
    public String h = "";
    public String j = "";
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));

    /* renamed from: m, reason: collision with root package name */
    public int f9484m = 1;

    public String BV() {
        return null;
    }

    public String CV() {
        return null;
    }

    public boolean FV() {
        return false;
    }

    @Override // X.InterfaceC897950Z4k
    public final Integer LJIJJLI() {
        return null;
    }

    public void LLLLLL() {
    }

    @Override // X.InterfaceC897950Z4k
    public final SearchData Ud() {
        return null;
    }

    public void d3() {
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/SearchBaseFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SearchBaseFragment";
    }

    public String getSearchId() {
        return null;
    }

    @Override // X.InterfaceC897950Z4k
    public final String getSearchKeyword() {
        return null;
    }

    @Override // X.InterfaceC897950Z4k
    public final String getSearchScene() {
        return null;
    }

    public void ik() {
    }

    public void uV() {
    }

    public void uu(SearchResultParam searchResultParam, FilterOption filterOption) {
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
    }

    public LogPbBean wV() {
        return null;
    }

    public Integer xV() {
        return null;
    }

    public SearchResultParam LJJ() {
        return this.c;
    }

    @Override // X.InterfaceC897950Z4k
    public final SearchResultParam UT() {
        return this.c;
    }

    public int getPageIndex() {
        return this.l;
    }

    public final ISearchKeywordContract$IKeywordPresenter AV() {
        return (ISearchKeywordContract$IKeywordPresenter) this.k.getValue();
    }

    public final FilterOption vV() {
        SearchResultParam searchResultParam = this.c;
        if (searchResultParam != null) {
            return searchResultParam.getFilterOption();
        }
        return null;
    }

    public final String zV() {
        return AV().getKeyword().LIZ;
    }

    public final boolean EV() {
        if (!Intrinsics.areEqual("pull_fresh", this.h) && !Intrinsics.areEqual("click_tips_pull_fresh", this.h) && !Intrinsics.areEqual("click_tab_pull_fresh", this.h)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC897950Z4k
    public final void sJ(int i) {
        this.f = i;
    }

    public void setPageIndex(int i) {
        this.l = i;
    }

    @Override // X.InterfaceC897950Z4k
    public final void vQ(SearchResultParam searchResultParam) {
        this.c = searchResultParam;
    }

    @Override // X.InterfaceC897950Z4k
    public final void FM(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.h = str;
    }

    @Override // X.InterfaceC897950Z4k
    public final void aS(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.g = str;
    }
}
