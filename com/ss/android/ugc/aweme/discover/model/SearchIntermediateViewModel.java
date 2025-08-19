package com.ss.android.ugc.aweme.discover.model;

import X.C086R;
import X.C0Z1B;
import X.C1168240gOh;
import X.C1IUN;
import X.C877210YMq;
import X.C893080Ytz;
import X.C895310Yxa;
import X.InterfaceC1163760gHT;
import X.InterfaceC1163780gHV;
import Y.AObjectS505S0100000_26;
import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.discover.model.input.KeyWordInputStatus;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.viewmodel.SearchKeyboardViewModel;
import com.ss.android.ugc.aweme.keyword.ISearchKeywordContract$IKeywordPresenter;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.SearchTimeParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchIntermediateViewModel extends ViewModel implements InterfaceC1163780gHV {
    public static final Companion Companion = new Companion();
    public boolean _openSquareWithoutAnim;
    public WeakReference<Function0<Unit>> coinRequestedCallBack;
    public boolean hasShownResultPage;
    public Boolean isBackFromVertical;
    public SearchKeyboardViewModel keyboardViewModel;
    public String keywordCache;
    public KeyWordInputStatus keywordInputStatusCache;
    public ISearchKeywordContract$IKeywordPresenter keywordPresenter;
    public Integer preIntermediateState;
    public SearchStateViewModel searchStateViewModel;
    public InterfaceC1163760gHT sugKeywordPresenter;
    public SearchTimeParam timeParam;
    public final Lazy _intermediateState$delegate = SearchIntermediateViewModelKt.LIZ(AFLambdaS300S0000000_4.get$arr$(269));
    public final Lazy openSearchParam$delegate = SearchIntermediateViewModelKt.LIZ(AFLambdaS324S0000000_26.get$arr$(202));
    public final Lazy searchTabIndex$delegate = SearchIntermediateViewModelKt.LIZ(AFLambdaS300S0000000_4.get$arr$(274));
    public final Lazy targetSearchTabType$delegate = SearchIntermediateViewModelKt.LIZ(AFLambdaS300S0000000_4.get$arr$(276));
    public final Lazy targetClickToMiddlePage$delegate = SearchIntermediateViewModelKt.LIZ(AFLambdaS300S0000000_4.get$arr$(275));
    public final Lazy dismissKeyboard$delegate = SearchIntermediateViewModelKt.LIZ(AFLambdaS300S0000000_4.get$arr$(270));
    public final Lazy isKeyBoardOpenOrHide$delegate = SearchIntermediateViewModelKt.LIZ(AFLambdaS300S0000000_4.get$arr$(273));
    public final Lazy dismissSearchSug$delegate = SearchIntermediateViewModelKt.LIZ(AFLambdaS300S0000000_4.get$arr$(272));
    public final NextLiveData<Boolean> deepThinkMid = new NextLiveData<>();
    public final NextLiveData<Boolean> deepThinkGeneral = new NextLiveData<>();
    public final NextLiveData<Boolean> deepThinkRes = new NextLiveData<>();
    public final NextLiveData<Boolean> deepThinkRefreshRes = new NextLiveData<>();
    public final NextLiveData<MotionEvent> vosMotionEventStatus = new NextLiveData<>();
    public Pair<Integer, Integer> lastIntermediatePageState = new Pair<>(0, 0);
    public int lastPageStateForMultiTab = 1;
    public Function0<String> getIntermediateContainer = AFLambdaS324S0000000_26.get$arr$(201);
    public final Lazy dismissKeyboardOnActionDown$delegate = SearchIntermediateViewModelKt.LIZ(AFLambdaS300S0000000_4.get$arr$(271));
    public boolean shouldShowKeyBoardWhenInit = true;
    public long openResultTime = -1;
    public Function0<Pair<Integer, Integer>> getSearchTvPosition = (SearchIntermediateViewModel$getSearchTvPosition$1) new Function0<Pair<? extends Integer, ? extends Integer>>() { // from class: com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel$getSearchTvPosition$1
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Pair<? extends Integer, ? extends Integer> invoke() {
            return new Pair<>(0, 0);
        }
    };
    public final Lazy searchMiddlePageInfo$delegate = SearchIntermediateViewModelKt.LIZ(AFLambdaS324S0000000_26.get$arr$(203));

    @JvmStatic
    public static final SearchIntermediateViewModel Yk1(FragmentActivity fragmentActivity) {
        Companion.getClass();
        return Companion.LIZIZ(fragmentActivity);
    }

    public final void Tl1() {
        this._openSquareWithoutAnim = true;
    }

    public final WeakReference<Function0<Unit>> Zk1() {
        return this.coinRequestedCallBack;
    }

    public final NextLiveData<Boolean> al1() {
        return this.deepThinkGeneral;
    }

    public final NextLiveData<Boolean> bl1() {
        return this.deepThinkMid;
    }

    public final NextLiveData<Boolean> cl1() {
        return this.deepThinkRefreshRes;
    }

    public final NextLiveData<Boolean> dl1() {
        return this.deepThinkRes;
    }

    public final Function0<String> il1() {
        return this.getIntermediateContainer;
    }

    public final Function0<Pair<Integer, Integer>> kl1() {
        return this.getSearchTvPosition;
    }

    public final boolean ll1() {
        return this.hasShownResultPage;
    }

    public final Pair<Integer, Integer> ml1() {
        return this.lastIntermediatePageState;
    }

    public final int nl1() {
        return this.lastPageStateForMultiTab;
    }

    public final long ol1() {
        return this.openResultTime;
    }

    public final SearchStateViewModel sl1() {
        return this.searchStateViewModel;
    }

    public final SearchTimeParam wl1() {
        return this.timeParam;
    }

    public final NextLiveData<MotionEvent> xl1() {
        return this.vosMotionEventStatus;
    }

    public final Boolean zl1() {
        return this.isBackFromVertical;
    }

    public final boolean ql1() {
        boolean z = this._openSquareWithoutAnim;
        this._openSquareWithoutAnim = false;
        return z;
    }

    public final NextLiveData<Boolean> Al1() {
        return (NextLiveData) this.isKeyBoardOpenOrHide$delegate.getValue();
    }

    public final boolean Cl1() {
        Integer num = this.preIntermediateState;
        if (num != null && 1 == num.intValue()) {
            return true;
        }
        return false;
    }

    public final boolean Dl1() {
        Integer num = this.preIntermediateState;
        if (num != null && num.intValue() == 0) {
            return true;
        }
        return false;
    }

    public final boolean El1() {
        Integer num = this.preIntermediateState;
        if (num != null && 2 == num.intValue()) {
            return true;
        }
        return false;
    }

    public final NextLiveData<Boolean> el1() {
        return (NextLiveData) this.dismissKeyboard$delegate.getValue();
    }

    public final NextLiveData<Boolean> fl1() {
        return (NextLiveData) this.dismissKeyboardOnActionDown$delegate.getValue();
    }

    public final NextLiveData<Boolean> gl1() {
        return (NextLiveData) this.dismissSearchSug$delegate.getValue();
    }

    public final String jl1() {
        if (this.shouldShowKeyBoardWhenInit) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public final NextLiveData<SearchResultParam> pl1() {
        return (NextLiveData) this.openSearchParam$delegate.getValue();
    }

    public final SearchMiddlePageInfo rl1() {
        return (SearchMiddlePageInfo) this.searchMiddlePageInfo$delegate.getValue();
    }

    public final NextLiveData<Integer> tl1() {
        return (NextLiveData) this.searchTabIndex$delegate.getValue();
    }

    public final NextLiveData<Boolean> ul1() {
        return (NextLiveData) this.targetClickToMiddlePage$delegate.getValue();
    }

    public final NextLiveData<String> vl1() {
        return (NextLiveData) this.targetSearchTabType$delegate.getValue();
    }

    public final NextLiveData<Integer> yl1() {
        return (NextLiveData) this._intermediateState$delegate.getValue();
    }

    public final boolean Bl1() {
        Integer value = yl1().getValue();
        if (value != null && 1 == value.intValue()) {
            return true;
        }
        return false;
    }

    public final boolean Fl1() {
        Integer value = yl1().getValue();
        if (value != null && value.intValue() == 0) {
            return true;
        }
        return false;
    }

    public final boolean Gl1() {
        Integer value = yl1().getValue();
        if (value != null && 2 == value.intValue()) {
            return true;
        }
        return false;
    }

    public final String hl1() {
        if (!Gl1() || !Dl1()) {
            return "middle_page";
        }
        if (Intrinsics.areEqual(this.isBackFromVertical, Boolean.TRUE)) {
            return "other";
        }
        return "general_search";
    }

    public final void Jl1(Boolean bool) {
        this.isBackFromVertical = bool;
    }

    public final void Kl1(WeakReference<Function0<Unit>> weakReference) {
        this.coinRequestedCallBack = weakReference;
    }

    public final void Ol1(SearchKeyboardViewModel searchKeyboardViewModel) {
        this.keyboardViewModel = searchKeyboardViewModel;
    }

    public final void Pl1(ISearchKeywordContract$IKeywordPresenter iSearchKeywordContract$IKeywordPresenter) {
        this.keywordPresenter = iSearchKeywordContract$IKeywordPresenter;
    }

    public final void Rl1(int i) {
        this.lastPageStateForMultiTab = i;
    }

    public final void Sl1(long j) {
        this.openResultTime = j;
    }

    public final void Ul1(SearchStateViewModel searchStateViewModel) {
        this.searchStateViewModel = searchStateViewModel;
    }

    public final void Vl1(boolean z) {
        this.shouldShowKeyBoardWhenInit = z;
    }

    public final void Yl1(SearchTimeParam searchTimeParam) {
        this.timeParam = searchTimeParam;
    }

    public final void Ll1(Function0<String> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.getIntermediateContainer = function0;
    }

    public final void Ml1(AObjectS505S0100000_26 aObjectS505S0100000_26) {
        Intrinsics.checkNotNullParameter(aObjectS505S0100000_26, "<set-?>");
        this.getSearchTvPosition = aObjectS505S0100000_26;
    }

    public final void Ql1(Pair<Integer, Integer> pair) {
        Intrinsics.checkNotNullParameter(pair, "<set-?>");
        this.lastIntermediatePageState = pair;
    }

    /* loaded from: classes15.dex */
    public static final class Companion {
        public static SearchIntermediateViewModel LIZ(View view) {
            FragmentActivity fragmentActivity;
            Activity activity = ViewUtils.getActivity(view);
            if (activity instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) activity;
            } else {
                fragmentActivity = null;
            }
            return LIZIZ(fragmentActivity);
        }

        @JvmStatic
        public static SearchIntermediateViewModel LIZIZ(FragmentActivity fragmentActivity) {
            if (fragmentActivity == null) {
                return new SearchIntermediateViewModel();
            }
            return (SearchIntermediateViewModel) C893080Ytz.LIZIZ(fragmentActivity, true).get(SearchIntermediateViewModel.class);
        }
    }

    public final void Nl1(int i) {
        Integer value = yl1().getValue();
        if (value == null || i != value.intValue()) {
            this.preIntermediateState = value;
        }
        if (i == 0) {
            this.hasShownResultPage = true;
        }
        yl1().setValue(Integer.valueOf(i));
    }

    public final void Xl1(InterfaceC1163760gHT interfaceC1163760gHT) {
        this.sugKeywordPresenter = interfaceC1163760gHT;
        String str = this.keywordCache;
        this.keywordCache = null;
        if (str != null && interfaceC1163760gHT != null) {
            interfaceC1163760gHT.LIZJ(str);
        }
        KeyWordInputStatus keyWordInputStatus = this.keywordInputStatusCache;
        this.keywordInputStatusCache = null;
        if (keyWordInputStatus != null) {
            InterfaceC1163760gHT interfaceC1163760gHT2 = this.sugKeywordPresenter;
            if (interfaceC1163760gHT2 != null) {
                interfaceC1163760gHT2.LJ(keyWordInputStatus.LIZ());
            }
            InterfaceC1163760gHT interfaceC1163760gHT3 = this.sugKeywordPresenter;
            if (interfaceC1163760gHT3 != null) {
                interfaceC1163760gHT3.LIZLLL(keyWordInputStatus.LIZIZ());
            }
        }
    }

    public final void Hl1(SearchResultParam param) {
        SearchEnterParam searchEnterParam;
        Intrinsics.checkNotNullParameter(param, "param");
        if (TextUtils.isEmpty(param.getKeyword())) {
            return;
        }
        param.setEnterPageType(hl1());
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null && ecommerceServiceLIZIZ.LJJJLL(param.getSearchEnterParam()) && !TextUtils.isEmpty(param.targetTab) && (searchEnterParam = param.getSearchEnterParam()) != null) {
            String targetTab = param.targetTab;
            Intrinsics.checkNotNullExpressionValue(targetTab, "targetTab");
            searchEnterParam.setTargetTabName(targetTab);
        }
        SearchStateViewModel searchStateViewModel = this.searchStateViewModel;
        if (searchStateViewModel == null || !searchStateViewModel.hasSearchContainerCreated) {
            C1IUN.LIZJ.LLJJJJ(param);
        }
        pl1().setValue(param);
        Nl1(0);
    }

    public final void Il1(String keyword, KeyWordInputStatus keyWordInputStatus) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Integer value = yl1().getValue();
        if (value != null && value.intValue() == 2) {
            InterfaceC1163760gHT interfaceC1163760gHT = this.sugKeywordPresenter;
            if (interfaceC1163760gHT == null || (strLIZ = interfaceC1163760gHT.LIZ()) == null) {
                strLIZ = "";
            }
            if (TextUtils.equals(keyword, strLIZ)) {
                return;
            }
        }
        Wl1(keyword, keyWordInputStatus);
        Nl1(2);
    }

    public final void Wl1(String str, KeyWordInputStatus keyWordInputStatus) {
        long jLIZIZ;
        String strLIZ;
        InterfaceC1163760gHT interfaceC1163760gHT = this.sugKeywordPresenter;
        if (interfaceC1163760gHT == null) {
            this.keywordCache = str;
            this.keywordInputStatusCache = keyWordInputStatus;
            return;
        }
        interfaceC1163760gHT.LIZJ(str);
        InterfaceC1163760gHT interfaceC1163760gHT2 = this.sugKeywordPresenter;
        if (interfaceC1163760gHT2 != null) {
            if (keyWordInputStatus == null || (strLIZ = keyWordInputStatus.LIZ()) == null) {
                strLIZ = "type_normal_input";
            }
            interfaceC1163760gHT2.LJ(strLIZ);
        }
        InterfaceC1163760gHT interfaceC1163760gHT3 = this.sugKeywordPresenter;
        if (interfaceC1163760gHT3 == null) {
            return;
        }
        if (keyWordInputStatus != null) {
            jLIZIZ = keyWordInputStatus.LIZIZ();
        } else {
            jLIZIZ = 0;
        }
        interfaceC1163760gHT3.LIZLLL(jLIZIZ);
    }

    /* JADX WARN: Type inference failed for: r0v26, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC1163780gHV
    public final void Ua0(Word word, int i, String str, JSONObject jSONObject, String str2, C1168240gOh c1168240gOh) {
        String groupId;
        String str3;
        String strOptString;
        String strOptString2;
        String str4;
        String str5;
        String str6;
        String str7;
        Intrinsics.checkNotNullParameter(word, "word");
        SearchResultParam searchResultParam = new SearchResultParam();
        searchResultParam.setSearchFrom("recom_search");
        searchResultParam.setOpenNewSearchContainer(false);
        searchResultParam.setKeyword(word.getWord());
        SearchEnterParam searchEnterParam = searchResultParam.getSearchEnterParam();
        String extra = null;
        if (searchEnterParam != null) {
            groupId = searchEnterParam.getGroupId();
        } else {
            groupId = null;
        }
        EventBusWrapper.post(new C086R(groupId, jSONObject));
        searchResultParam.setClientEngineExtra(str2);
        if (c1168240gOh != null) {
            str3 = c1168240gOh.LJII;
        } else {
            str3 = null;
        }
        searchResultParam.setClientServerExtra(str3);
        if (jSONObject != null) {
            strOptString = jSONObject.optString("recommend_word_session_id");
        } else {
            strOptString = null;
        }
        searchResultParam.setQrecImprId(strOptString);
        if (jSONObject != null) {
            strOptString2 = jSONObject.optString("recommend_word_id");
        } else {
            strOptString2 = null;
        }
        searchResultParam.setQrecQueryId(strOptString2);
        if (jSONObject != null) {
            JSONObject jSONObject2 = new JSONObject();
            SearchEnterParam searchEnterParam2 = searchResultParam.getSearchEnterParam();
            if (searchEnterParam2 != null) {
                extra = searchEnterParam2.getExtra();
            }
            C0Z1B.LIZLLL(extra, jSONObject2);
            C0Z1B.LJ(jSONObject2, jSONObject, true);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            SearchEnterParam searchEnterParam3 = searchResultParam.getSearchEnterParam();
            if (searchEnterParam3 != null) {
                searchEnterParam3.setExtra(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        searchResultParam.targetTab = str;
        String str8 = "";
        if (c1168240gOh == null || (str4 = c1168240gOh.LJIIJJI) == null) {
            str4 = "";
        }
        searchResultParam.setSaleType(str4);
        if (c1168240gOh == null || (str5 = c1168240gOh.LJIIL) == null) {
            str5 = "";
        }
        searchResultParam.setSaleStyle(str5);
        if (c1168240gOh == null || (str6 = c1168240gOh.LJIILIIL) == null) {
            str6 = "";
        }
        searchResultParam.setSaleTextContent(str6);
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null) {
            Intrinsics.checkNotNull(searchResultParam);
            iSearchBusinessServiceLIZIZ.LJ(searchResultParam);
        }
        if (c1168240gOh != null && (str7 = c1168240gOh.LJIIJ) != null) {
            str8 = str7;
        }
        searchResultParam.setTransEventExtra(str8);
        Intrinsics.checkNotNull(searchResultParam);
        Hl1(searchResultParam);
    }
}
