package com.ss.android.ugc.aweme.search.common;

import X.C0ZC8;
import X.C1169910gRO;
import X.C1171180gTR;
import X.C1175500gaP;
import X.C1176270gbe;
import X.C1178160geh;
import X.C891830Yry;
import X.InterfaceC1174560gYt;
import X.InterfaceC1175240gZz;
import X.InterfaceC1175480gaN;
import X.InterfaceC1178390gf4;
import X.InterfaceC1181990gks;
import X.InterfaceC897950Z4k;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmPageInstance;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.newhubble.model.SearchData;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.result.ECSearchResultListPresenter;
import com.ss.android.ugc.aweme.search.common.result.recycler.ECScrollViewController;
import com.ss.android.ugc.aweme.search.ecommerce.api.srp.ECSearchBizScene;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.SugExtra;
import com.ss.android.ugc.aweme.search.tasks.When;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS439S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class ECHybridSearchResultFragment extends ECSearchResultFragment implements InterfaceC897950Z4k, InterfaceC1175480gaN {
    public int T;
    public SearchResultParam V;
    public final String U = "ecommerce";
    public final int W = R.color.BGPrimary;

    /* renamed from: X, reason: collision with root package name */
    public final ECSearchBizScene f12033X = ECSearchBizScene.HYBRID_SEARCH;

    /* renamed from: Y, reason: collision with root package name */
    public final C1175500gaP f12034Y = new C1175500gaP(false, true, false);
    public final Lazy Z = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 780));

    @Override // X.InterfaceC1176160gbT
    public final void Cy() {
    }

    @Override // X.InterfaceC897950Z4k
    public final void FM(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
    }

    @Override // X.InterfaceC897950Z4k
    public final Integer LJIJJLI() {
        return null;
    }

    @Override // X.InterfaceC1176160gbT
    public final void LJJJJI() {
    }

    @Override // X.InterfaceC897950Z4k
    public final void LLLLLL() {
    }

    @Override // X.InterfaceC897950Z4k
    public final SearchData Ud() {
        return null;
    }

    @Override // X.InterfaceC897950Z4k
    public final void aS(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
    }

    @Override // X.InterfaceC1176160gbT
    public final void ae() {
    }

    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment, X.InterfaceC1175140gZp
    public final void d3() {
        this.x = true;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/common/ECHybridSearchResultFragment";
    }

    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ECHybridSearchResultFragment";
    }

    @Override // X.InterfaceC897950Z4k
    public final String getSearchKeyword() {
        return null;
    }

    @Override // X.InterfaceC897950Z4k
    public final String getSearchScene() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
    public final int getTheme() {
        return 0;
    }

    @Override // X.InterfaceC897950Z4k
    public final void ik() {
    }

    @Override // X.InterfaceC897950Z4k
    public final void sJ(int i) {
    }

    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
    public final int EV() {
        return this.W;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
    public final ECSearchBizScene HV() {
        return this.f12033X;
    }

    @Override // X.InterfaceC897950Z4k, X.C0Z56
    public final SearchResultParam LJJ() {
        return this.V;
    }

    @Override // X.InterfaceC897950Z4k
    public final SearchResultParam UT() {
        return this.V;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment, X.InterfaceC1175140gZp
    public final int getPageIndex() {
        return this.T;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
    public final String o2() {
        return this.U;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
    public final C1175500gaP wV() {
        return this.f12034Y;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
    public final void registerBtm() {
        BtmSDK.INSTANCE.registerPageInstance(new BtmPageInstance(new WeakReference(this), "a1128.b6074", true, false, false, null));
    }

    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
    public final void RV() {
        if (this.c && getUserVisibleHint() && this.x) {
            InterfaceC1181990gks interfaceC1181990gksIV = IV();
            if (interfaceC1181990gksIV != null) {
                hashCode();
                interfaceC1181990gksIV.LIZIZ(AFLambdaS439S0000000_26.get$arr$(11));
            }
            SV(false);
        }
        super.RV();
    }

    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment, X.InterfaceC1175140gZp
    public final void setPageIndex(int i) {
        this.T = i;
    }

    @Override // X.InterfaceC897950Z4k
    public final void vQ(SearchResultParam searchResultParam) {
        this.V = searchResultParam;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        InterfaceC1178390gf4 interfaceC1178390gf4LJIIIZ;
        SearchBackgroundConfig searchBackgroundConfig;
        FrameLayout frameLayout;
        InterfaceC1175240gZz interfaceC1175240gZzLJII;
        if (z) {
            C1169910gRO.LIZ(getActivity()).LIZJ(When.SEARCH_RESULT_PAGE_SHOW, new C0ZC8("goods"));
        } else {
            C1169910gRO.LIZ(getActivity()).LIZJ(When.SEARCH_RESULT_PAGE_HIDE, new C0ZC8("goods"));
        }
        InterfaceC1181990gks interfaceC1181990gksIV = IV();
        if (interfaceC1181990gksIV != null && (interfaceC1178390gf4LJIIIZ = interfaceC1181990gksIV.LJIIIZ()) != null) {
            int i = this.T;
            InterfaceC1181990gks interfaceC1181990gksIV2 = IV();
            if (interfaceC1181990gksIV2 != null && (interfaceC1175240gZzLJII = interfaceC1181990gksIV2.LJII()) != null) {
                interfaceC1175240gZzLJII.Nc(this.T);
            }
            SearchCommodityAggregateResponse searchCommodityAggregateResponse = FV().q;
            FrameLayout frameLayout2 = null;
            if (searchCommodityAggregateResponse != null) {
                searchBackgroundConfig = searchCommodityAggregateResponse.getSearchBackgroundConfig();
            } else {
                searchBackgroundConfig = null;
            }
            ECSearchResultListPresenter eCSearchResultListPresenter = this.z;
            if (eCSearchResultListPresenter != null) {
                frameLayout2 = eCSearchResultListPresenter.C;
                frameLayout = eCSearchResultListPresenter.B;
            } else {
                frameLayout = null;
            }
            interfaceC1178390gf4LJIIIZ.LIZ(z, i, searchBackgroundConfig, frameLayout2, frameLayout, (InterfaceC1174560gYt) ViewModelProviders.of(this).get(ECScrollViewController.class));
        }
        super.setUserVisibleHint(z);
    }

    public final void SV(boolean z) {
        boolean z2;
        SearchResultParam searchResultParam;
        Boolean boolValueOf;
        String second;
        SearchResultParam searchResultParam2;
        C1178160geh c1178160geh;
        Pair<String, String> pair;
        Pair<String, String> pair2;
        SearchResultParam searchResultParam3;
        String str = C1176270gbe.LJIJI;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z2 = false;
        } else {
            z2 = true;
        }
        String first = null;
        if (!z2) {
            SearchResultParam searchResultParam4 = this.V;
            if (searchResultParam4 != null) {
                searchResultParam4.setEnterMethod(str);
            }
            FM(str);
            if (!z && (searchResultParam3 = AV().getSearchResultParam()) != null) {
                searchResultParam3.setEnterMethod(str);
            }
            C1176270gbe.LJIJI = null;
            return;
        }
        if (C1176270gbe.LIZJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("processAbNormalSource SearchContext.searchClickMore, direct jump = ");
            SearchResultParam searchResultParam5 = this.V;
            if (searchResultParam5 != null) {
                boolValueOf = Boolean.valueOf(searchResultParam5.isDirectJump());
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            Logger.d("SrpProxyDebug", StringBuilderCache.release(sb));
            SearchResultParam searchResultParam6 = this.V;
            if (searchResultParam6 != null && !searchResultParam6.isDirectJump()) {
                C1178160geh c1178160geh2 = (C1178160geh) this.Z.getValue();
                if (c1178160geh2 != null && (pair2 = c1178160geh2.j) != null) {
                    first = pair2.getFirst();
                }
                if (!Intrinsics.areEqual(first, C1176270gbe.LJIILL) || (c1178160geh = (C1178160geh) this.Z.getValue()) == null || (pair = c1178160geh.j) == null || (second = pair.getSecond()) == null) {
                    second = "click_more_general_list";
                }
                SearchResultParam searchResultParam7 = this.V;
                if (searchResultParam7 != null) {
                    searchResultParam7.setEnterMethod(second);
                }
                if (!z && (searchResultParam2 = AV().getSearchResultParam()) != null) {
                    searchResultParam2.setEnterMethod(second);
                }
            }
            C1176270gbe.LJI(false);
            return;
        }
        if (!C1176270gbe.LJIIJ || C1176270gbe.LJIIL == this.T) {
            return;
        }
        SearchResultParam searchResultParam8 = this.V;
        if (searchResultParam8 != null) {
            searchResultParam8.setEnterMethod("switch_tab");
        }
        if (z || (searchResultParam = AV().getSearchResultParam()) == null) {
            return;
        }
        searchResultParam.setEnterMethod("switch_tab");
    }

    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment, com.ss.android.ugc.aweme.search.common.base.ECSearchBaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) throws JSONException {
        String searchFrom;
        String keyword;
        int iHashCode;
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("search_key");
            String keyword2 = null;
            if (serializable instanceof SearchResultParam) {
                SearchResultParam searchResultParam = (SearchResultParam) serializable;
                SearchResultParam searchResultParamCopy = searchResultParam.copy();
                this.V = searchResultParamCopy;
                if (searchResultParamCopy != null) {
                    searchResultParamCopy.setIndex(this.T);
                }
                SearchResultParam searchResultParam2 = this.V;
                if (searchResultParam2 != null) {
                    searchResultParam2.tabName = this.U;
                }
                int iIntValue = 0;
                if (searchResultParam2 != null) {
                    FragmentActivity activity = getActivity();
                    if (activity != null) {
                        iHashCode = activity.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    searchResultParam2.activityCode = iHashCode;
                }
                SearchResultParam searchResultParam3 = this.V;
                if (searchResultParam3 != null) {
                    searchResultParam3.fragmentCode = hashCode();
                }
                String searchFrom2 = searchResultParam.getSearchFrom();
                Intrinsics.checkNotNullExpressionValue(searchFrom2, "getSearchFrom(...)");
                aS(searchFrom2);
                searchResultParam.getNeedCorrect();
                String enterMethod = searchResultParam.getEnterMethod();
                if (enterMethod != null && enterMethod.length() != 0) {
                    searchFrom = searchResultParam.getEnterMethod();
                } else {
                    searchFrom = searchResultParam.getSearchFrom();
                }
                Intrinsics.checkNotNull(searchFrom);
                FM(searchFrom);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCreate current keyword = ");
                SearchResultParam searchResultParam4 = this.V;
                if (searchResultParam4 != null) {
                    keyword = searchResultParam4.getKeyword();
                } else {
                    keyword = null;
                }
                sb.append(keyword);
                Logger.d("SrpProxyDebug", StringBuilderCache.release(sb));
                SV(true);
                SearchResultParam searchResultParam5 = this.V;
                if (searchResultParam5 != null) {
                    ECSearchParam.Builder builder = new ECSearchParam.Builder();
                    SearchEnterParam searchEnterParam = searchResultParam5.getSearchEnterParam();
                    String str = "";
                    if (searchEnterParam != null) {
                        String enterSearchFrom = searchEnterParam.getEnterSearchFrom();
                        if (enterSearchFrom == null) {
                            enterSearchFrom = "";
                        }
                        builder.setEnterFrom(enterSearchFrom);
                        builder.setEnterFromSecond(searchEnterParam.getEnterFromSecond());
                        builder.setPreviousPage(searchEnterParam.getPreviousPage());
                        builder.setGroupId(searchEnterParam.getGroupId());
                        builder.setAuthorId(searchEnterParam.getAuthorId());
                        builder.setAuthorName(searchEnterParam.getAuthorName());
                        builder.setShowContent(searchEnterParam.getShowContent());
                        builder.setShowContentGid(searchEnterParam.getShowContentGid());
                        builder.setDisplayHint(searchEnterParam.getDisplayHint());
                        builder.setSearchHint(searchEnterParam.getSearchHint());
                        builder.setSearchHintWordId(searchEnterParam.getSearchHintWordId());
                        builder.setSearchHintWordLogId(searchEnterParam.getSearchHintWordLogId());
                        builder.setSearchHintIcon(searchEnterParam.getSearchHintIcon());
                        builder.setHintIconText(searchEnterParam.getHintIconText());
                        builder.setHintIconTagType(searchEnterParam.getHintIconTagType());
                        builder.setHintIconRecommendReason(searchEnterParam.getHintIconRecommendReason());
                        builder.setTrendingWordsFrom(searchEnterParam.getTrendingWordsFrom());
                        builder.setMobParamsExtra(searchEnterParam.getMobParamsExtra());
                        builder.setLastScene(searchEnterParam.getLastScene());
                        builder.setPassThroughParams(searchEnterParam.getEcommercePassThroughParams());
                        builder.setEntranceTab(searchEnterParam.getEntranceTab());
                        builder.setEcomMarketAddress(searchEnterParam.getEcomMarketAddress());
                        builder.setPendantParams(searchEnterParam.getPendantParams());
                        builder.setEnterGroupId(searchEnterParam.getEnterGroupId());
                        builder.setVideoPhWord(searchEnterParam.getVideoPhWord());
                        builder.setVideoPhWordInfo(searchEnterParam.getVideoPhWordInfo());
                        String searchStyle = searchEnterParam.getSearchStyle();
                        if (searchStyle == null) {
                            searchStyle = "";
                        }
                        builder.setSearchStyle(searchStyle);
                        builder.setMiddlePageParams(searchEnterParam.getIntermediatePageParams());
                        builder.setExtra(searchEnterParam.getExtra());
                        builder.setEcomSceneId(searchEnterParam.getEcomSceneId());
                        builder.setSearchEntranceStyle(searchEnterParam.getHomepageMallSearchStyle());
                        Integer homepageMallSearchButton = searchEnterParam.getHomepageMallSearchButton();
                        if (homepageMallSearchButton != null) {
                            iIntValue = homepageMallSearchButton.intValue();
                        }
                        builder.setSearchButton(iIntValue);
                        builder.setSearchChannel(searchEnterParam.getSearchChannel());
                        builder.setVideoInfoExtra(searchEnterParam.getVideoInfoExtra());
                        builder.setFromGroupId(searchEnterParam.getFromGroupId());
                        builder.setAwemeId(searchEnterParam.getAwemeId());
                        builder.setFeedPlayDuration(searchEnterParam.getFeedPlayDuration());
                        builder.setHideSug(!searchEnterParam.getShouldShowSug() ? 1 : 0);
                        builder.setSugHint(searchEnterParam.getSugHint());
                        SugExtra sugExtra = searchEnterParam.getSugExtra();
                        if (sugExtra != null) {
                            keyword2 = GsonUtil.toJson(sugExtra);
                        }
                        builder.setSugExtra(keyword2);
                        builder.setPassThroughMarketingInfo(searchEnterParam.getPassThroughMarketingInfo());
                        builder.setNeedBack2Origin(searchEnterParam.getShouldDismissSearchResultPageWhenBack());
                        builder.setShowKeyboard(searchEnterParam.getShowKeyboard());
                        builder.setKeyword(searchEnterParam.getKeyword());
                        builder.setTargetTabName(searchEnterParam.getTargetTabName());
                        builder.setShouldKeepOneCommodityTab(searchEnterParam.getShouldKeepOneCommodityTab());
                        builder.setSourceBtmToken(searchEnterParam.getSourceBtmToken());
                        builder.setSearchConfig(searchEnterParam.getSearchConfig());
                        String searchFrom3 = searchEnterParam.getSearchFrom();
                        if (searchFrom3 == null) {
                            searchFrom3 = "";
                        }
                        builder.setSearchFrom(searchFrom3);
                        builder.setEnterMethod(searchEnterParam.getEnterMethod());
                    }
                    builder.setKeyword(searchResultParam5.getKeyword());
                    List<String> keywordList = searchResultParam5.getKeywordList();
                    Intrinsics.checkNotNullExpressionValue(keywordList, "getKeywordList(...)");
                    builder.setKeywordList(keywordList);
                    builder.setBaseKeyword(searchResultParam5.getBaseKeyword());
                    String searchFrom4 = searchResultParam5.getSearchFrom();
                    if (searchFrom4 != null) {
                        str = searchFrom4;
                    }
                    builder.setSearchFrom(str);
                    builder.setWordReason(searchResultParam5.getWordReason());
                    builder.setEnterMethod(searchResultParam5.getEnterMethod());
                    builder.setClientEngineExtra(searchResultParam5.getClientEngineExtra());
                    builder.setHintIconTagType(searchResultParam5.getSaleStyle());
                    builder.setHintIconRecommendReason(searchResultParam5.getSaleType());
                    builder.setTransEventExtra(searchResultParam5.getTransEventExtra());
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(MiPushMessage.KEY_CONTENT, searchResultParam5.getSaleTextContent());
                    builder.setHintIconText(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    builder.setPageType(1);
                    ECSearchParam eCSearchParamBuild = builder.build();
                    eCSearchParamBuild.setSearchResultParam(searchResultParam5);
                    eCSearchParamBuild.setSearchEnterParam(searchResultParam5.getSearchEnterParam());
                    arguments.putSerializable("search_key", eCSearchParamBuild);
                }
            } else if (serializable instanceof ECSearchParam) {
                this.V = ((ECSearchParam) serializable).getSearchResultParam();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Hybrid SRP recreate: onCreate current keyword = ");
                SearchResultParam searchResultParam6 = this.V;
                if (searchResultParam6 != null) {
                    keyword2 = searchResultParam6.getKeyword();
                }
                sb2.append(keyword2);
                sb2.append(", pageIndex = ");
                sb2.append(this.T);
                Logger.d("SrpProxyDebug", StringBuilderCache.release(sb2));
            }
            InterfaceC1181990gks interfaceC1181990gksIV = IV();
            if (interfaceC1181990gksIV != null) {
                hashCode();
                interfaceC1181990gksIV.LIZIZ(AFLambdaS439S0000000_26.get$arr$(10));
            }
        }
        super.onCreate(bundle);
    }

    @Override // X.InterfaceC1175480gaN
    public final Map<String, BcmParams> xs(String pageBtm, Map<String, BcmParams> pageParams) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(pageBtm, "pageBtm");
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        BcmParams bcmParams = pageParams.get("page_show");
        if (bcmParams == null) {
            bcmParams = new BcmParams();
        }
        C891830Yry c891830Yry = this.Q;
        if (c891830Yry != null) {
            strLIZIZ = C1171180gTR.LIZIZ(c891830Yry.hashCode());
        } else {
            strLIZIZ = null;
        }
        bcmParams.put("search_id", strLIZIZ);
        pageParams.put("page_show", bcmParams);
        return pageParams;
    }

    @Override // X.InterfaceC1163690gHM
    public final void uu(SearchResultParam searchResultParam, FilterOption filterOption) {
        String str;
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        this.V = searchResultParam;
        if (this.v != null) {
            AV().setSearchResultParam(searchResultParam);
            AV().setKeyword(searchResultParam.getKeyword());
            SearchResultParam searchResultParam2 = AV().getSearchResultParam();
            if (searchResultParam2 != null && (str = searchResultParam2.targetTab) != null && !TextUtils.isEmpty(str)) {
                SearchEnterParam searchEnterParam = AV().getSearchEnterParam();
                if (searchEnterParam != null) {
                    searchEnterParam.setTargetTabName(str);
                }
                AV().setTargetTabName(str);
            }
            kn(AV());
        }
    }

    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment, com.ss.android.ugc.aweme.search.common.base.ECSearchBaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (bundle != null) {
            return null;
        }
        return super.onCreateView(inflater, viewGroup, bundle);
    }
}
