package com.ss.android.ugc.aweme.discover.commodity.fragment;

import X.C1164630gIs;
import X.C1165130gJg;
import X.C1165460gKD;
import X.C1165480gKF;
import X.C1165490gKG;
import X.C1165500gKH;
import X.C1165660gKX;
import X.C1166950gMc;
import X.C1168140gOX;
import X.C1IUN;
import X.C890450Ypk;
import X.C891280Yr5;
import X.C891590Yra;
import X.C895310Yxa;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.model.SearchStateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.SearchSugResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.RecommendWordMob;
import com.ss.android.ugc.aweme.discover.model.suggest.SugGoodsKt;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.mob.TrendingShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsClickMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.SugExtra;
import com.ss.android.ugc.aweme.search.utils.SearchInternal;
import com.ss.android.ugc.aweme.settings.ECPredictPrefetchOptAB;
import com.ss.android.ugc.aweme.settings.ECSearchPredictAB;
import com.ss.android.ugc.aweme.settings.ECSearchPredictEntranceAB;
import com.ss.android.ugc.aweme.settings.newdesgin.SearchNewDesignEraAB;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes20.dex */
public final class SearchIntermediateCommodityFragment extends C1165660gKX {
    public LinearLayout G;
    public TextView H;
    public View I;

    /* renamed from: J, reason: collision with root package name */
    public RecyclerView f9359J;
    public Boolean M;
    public final Lazy K = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 65));
    public final C1165490gKG L = new C1165490gKG(this);
    public final Lazy N = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 66));

    @Override // X.C1165660gKX, com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment, com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/commodity/fragment/SearchIntermediateCommodityFragment";
    }

    @Override // X.C1165660gKX, com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment, com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchIntermediateCommodityFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment, com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C1166950gMc.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment
    public final C1165130gJg GV() {
        return (C1165130gJg) this.N.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment
    public final void XV() throws JSONException {
        super.XV();
        C1166950gMc.LIZJ(getContext());
    }

    @Override // X.C1165660gKX, com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment
    public final void initAdapter() {
        super.initAdapter();
        C1165460gKD c1165460gKDJW = jW();
        if (c1165460gKDJW != null) {
            c1165460gKDJW.b = this;
        }
    }

    public final C1165460gKD jW() {
        return (C1165460gKD) this.K.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment
    public final String IV() {
        FragmentActivity fragmentActivity;
        Context context = getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(fragmentActivity);
        if (searchEnterParamLJIJJLI == null) {
            return null;
        }
        return searchEnterParamLJIJJLI.getEnterSearchFrom();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment
    public final void eW() {
        LinearLayout linearLayout = this.G;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        if (this.M == null) {
            this.M = Boolean.TRUE;
        }
    }

    public final boolean hW() {
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null) {
            return ecommerceServiceLIZIZ.LJJIIZ(getContext());
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment
    public final void xV() {
        C1165460gKD c1165460gKDJW = jW();
        if (c1165460gKDJW != null) {
            c1165460gKDJW.LLLLIL(null);
        }
        C1165460gKD c1165460gKDJW2 = jW();
        if (c1165460gKDJW2 != null) {
            c1165460gKDJW2.notifyDataSetChanged();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment
    public final String JV() {
        FragmentActivity fragmentActivity;
        SugExtra sugExtra;
        String sugSource;
        Context context = getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(fragmentActivity);
        if (searchEnterParamLJIJJLI == null || (sugExtra = searchEnterParamLJIJJLI.getSugExtra()) == null || (sugSource = sugExtra.getSugSource()) == null) {
            return "ecom_order";
        }
        return sugSource;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment
    public final void NV() {
        LinearLayout linearLayout = this.G;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        RecyclerView recyclerView = this.f9359J;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        TextView textView = this.H;
        if (textView != null) {
            textView.setVisibility(8);
        }
        View view = this.I;
        if (view != null) {
            view.setVisibility(8);
        }
        if (this.M != null) {
            if (C1164630gIs.g != null) {
                C1164630gIs.g = "";
            }
            this.M = Boolean.FALSE;
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment
    public final void OV(View view) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(view, "view");
        this.G = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kad);
        this.f9359J = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kac);
        this.H = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2d9_res_0x7f0ab8b2);
        this.I = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kab);
        Context context = getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        C891590Yra c891590YraLIZ = C891280Yr5.LIZ(fragmentActivity);
        if (c891590YraLIZ != null) {
            C1165490gKG themeChangeListener = this.L;
            Intrinsics.checkNotNullParameter(themeChangeListener, "themeChangeListener");
            c891590YraLIZ.a.add(new WeakReference<>(themeChangeListener));
            themeChangeListener.LIZ();
        }
        RecyclerView recyclerView = this.f9359J;
        if (recyclerView != null) {
            recyclerView.setItemAnimator(null);
            recyclerView.setAdapter(jW());
        }
        if (getContext() != null) {
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.white);
            float fDip2Px = UIUtils.dip2Px(getContext(), 20.0f);
            float[] fArr = {fDip2Px, fDip2Px, fDip2Px, fDip2Px, 0.0f, 0.0f, 0.0f, 0.0f};
            float fDip2Px2 = UIUtils.dip2Px(getContext(), 8.0f);
            float fDip2Px3 = UIUtils.dip2Px(getContext(), 8.0f);
            if (SearchNewDesignEraAB.INSTANCE.enable()) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadii(fArr);
                gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.recycler_view);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w_3_res_0x7f0a97f7);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                }
                ViewExtensionFunctionsKt.setMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 0, (int) fDip2Px3, 0, 0);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, (int) fDip2Px2, 0, 0);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment
    public final void KV(SearchSugResponse response) {
        boolean z;
        boolean z2;
        String strLIZ;
        TextPaint paint;
        float fDp2px;
        String queryId;
        Intrinsics.checkNotNullParameter(response, "response");
        List<SearchSugEntity> listLJJLIIIJLJLI = response.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI != null && !listLJJLIIIJLJLI.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        RecyclerView.Adapter adapter = null;
        if (z) {
            kW(null, response);
            return;
        }
        RecyclerView recyclerView = this.f9359J;
        if (recyclerView != null) {
            adapter = recyclerView.getAdapter();
        }
        if (!(adapter instanceof C1165460gKD)) {
            return;
        }
        C1165480gKF c1165480gKFLJJLIIJ = response.LJJLIIJ();
        if (hW() && c1165480gKFLJJLIIJ != null) {
            String strLIZIZ = c1165480gKFLJJLIIJ.LIZIZ();
            if (strLIZIZ != null && strLIZIZ.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                TextView textView = this.H;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                RecyclerView recyclerView2 = this.f9359J;
                if (recyclerView2 != null) {
                    recyclerView2.setPadding(UnitUtils.dp2px(16.0d), UnitUtils.dp2px(10.0d), UnitUtils.dp2px(8.0d), UnitUtils.dp2px(9.0d));
                }
            } else {
                TextView textView2 = this.H;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                RecyclerView recyclerView3 = this.f9359J;
                if (recyclerView3 != null) {
                    recyclerView3.setPadding(UnitUtils.dp2px(0.0d), UnitUtils.dp2px(10.0d), UnitUtils.dp2px(8.0d), UnitUtils.dp2px(9.0d));
                }
                TextView textView3 = this.H;
                if (textView3 != null) {
                    textView3.setText(c1165480gKFLJJLIIJ.LIZIZ());
                }
            }
            C1165460gKD c1165460gKDJW = jW();
            if (c1165460gKDJW != null) {
                c1165460gKDJW.c = response.getRequestId();
            }
            C1165460gKD c1165460gKDJW2 = jW();
            if (c1165460gKDJW2 != null) {
                RecommendWordMob recommendWordMob = response.getRecommendWordMob();
                if (recommendWordMob != null) {
                    queryId = recommendWordMob.getQueryId();
                } else {
                    queryId = null;
                }
                c1165460gKDJW2.d = queryId;
            }
            C1165460gKD c1165460gKDJW3 = jW();
            if (c1165460gKDJW3 != null) {
                c1165460gKDJW3.e = JK();
            }
            C1165500gKH c1165500gKHLIZ = c1165480gKFLJJLIIJ.LIZ();
            if (c1165500gKHLIZ != null) {
                strLIZ = c1165500gKHLIZ.LIZ();
            } else {
                strLIZ = null;
            }
            if (Intrinsics.areEqual(strLIZ, ProfileManager.VERSION)) {
                RecyclerView recyclerView4 = this.f9359J;
                if (recyclerView4 != null) {
                    recyclerView4.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
                }
                kW(c1165480gKFLJJLIIJ.LIZLLL(), response);
                return;
            }
            RecyclerView recyclerView5 = this.f9359J;
            if (recyclerView5 != null) {
                final Context context = getContext();
                recyclerView5.setLayoutManager(new LinearLayoutManager(context) { // from class: com.ss.android.ugc.aweme.discover.commodity.fragment.SearchIntermediateCommodityFragment$handleGuessSug$1
                    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                    public final boolean canScrollHorizontally() {
                        return false;
                    }
                });
            }
            TextView textView4 = this.H;
            if (textView4 != null) {
                paint = textView4.getPaint();
            } else {
                paint = null;
            }
            Paint paint2 = new Paint(paint);
            ArrayList arrayList = new ArrayList();
            String strLIZIZ2 = c1165480gKFLJJLIIJ.LIZIZ();
            if (strLIZIZ2 != null && strLIZIZ2.length() != 0) {
                fDp2px = UnitUtils.dp2px(20.0d) + paint2.measureText(c1165480gKFLJJLIIJ.LIZIZ()) + UnitUtils.dp2px(10.0d);
            } else {
                fDp2px = UnitUtils.dp2px(16.0d);
            }
            List<SearchSugEntity> listLIZLLL = c1165480gKFLJJLIIJ.LIZLLL();
            if (listLIZLLL != null) {
                for (SearchSugEntity searchSugEntity : listLIZLLL) {
                    float fDp2px2 = fDp2px + UnitUtils.dp2px(10.0d) + paint2.measureText(searchSugEntity.LIZ()) + UnitUtils.dp2px(10.0d);
                    if (fDp2px2 > DeviceUtils.getEquipmentWidth(getContext())) {
                        break;
                    }
                    arrayList.add(searchSugEntity);
                    fDp2px = fDp2px2 + UnitUtils.dp2px(8.0d);
                }
            }
            kW(arrayList, response);
            return;
        }
        if (!hW()) {
            return;
        }
        RecyclerView recyclerView6 = this.f9359J;
        if (recyclerView6 != null) {
            recyclerView6.setVisibility(8);
        }
        TextView textView5 = this.H;
        if (textView5 != null) {
            textView5.setVisibility(8);
        }
        View view = this.I;
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }

    public final void kW(List<? extends SearchSugEntity> list, SearchSugResponse searchSugResponse) {
        String imprId;
        if (list != null && list.size() >= 2) {
            RecyclerView recyclerView = this.f9359J;
            if (recyclerView != null) {
                recyclerView.setVisibility(0);
            }
            View view = this.I;
            if (view != null) {
                view.setVisibility(0);
            }
            C1165460gKD c1165460gKDJW = jW();
            if (c1165460gKDJW != null) {
                c1165460gKDJW.LLLLIL(list);
            }
            C1165460gKD c1165460gKDJW2 = jW();
            if (c1165460gKDJW2 != null) {
                c1165460gKDJW2.notifyDataSetChanged();
            }
            LogPbBean logPb = searchSugResponse.getLogPb();
            String queryId = null;
            if (logPb == null || (imprId = logPb.getImprId()) == null) {
                imprId = "";
            }
            RecommendWordMob recommendWordMob = searchSugResponse.getRecommendWordMob();
            if (recommendWordMob != null) {
                queryId = recommendWordMob.getQueryId();
            }
            int size = list.size();
            TrendingShowMobEvent trendingShowMobEvent = new TrendingShowMobEvent();
            trendingShowMobEvent.LLIIL("sug");
            trendingShowMobEvent.LLF("recom_sug");
            trendingShowMobEvent.LJZI(getSearchEnterFrom());
            trendingShowMobEvent.LJJLIIIJ(imprId);
            trendingShowMobEvent.LJLLLLLL(queryId);
            trendingShowMobEvent.LJZ(JK());
            trendingShowMobEvent.LLIIJI(Integer.valueOf(size));
            trendingShowMobEvent.LJLJLJ();
            trendingShowMobEvent.post();
            return;
        }
        RecyclerView recyclerView2 = this.f9359J;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(8);
        }
        TextView textView = this.H;
        if (textView != null) {
            textView.setVisibility(8);
        }
        View view2 = this.I;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    @Override // X.C1165660gKX, com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = inflater.getContext();
        if (context != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            SearchEnterParam searchEnterParamLLIIIILZ = C1IUN.LIZJ.LLIIIILZ();
            if (searchEnterParamLLIIIILZ != null) {
                String ecomSceneId = searchEnterParamLLIIIILZ.getEcomSceneId();
                String str = "";
                if (ecomSceneId == null) {
                    ecomSceneId = "";
                }
                linkedHashMap.put("ecom_scene_id", ecomSceneId);
                String enterSearchFrom = searchEnterParamLLIIIILZ.getEnterSearchFrom();
                if (enterSearchFrom == null) {
                    enterSearchFrom = "";
                }
                linkedHashMap.put("enter_from", enterSearchFrom);
                String enterFromSecond = searchEnterParamLLIIIILZ.getEnterFromSecond();
                if (enterFromSecond != null) {
                    str = enterFromSecond;
                }
                linkedHashMap.put("enter_from_second", str);
            }
            C1166950gMc.LIZ(context, linkedHashMap);
        }
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment, X.InterfaceC1164900gJJ
    public final void jQ(SearchSugEntity entity, String str, String str2, String str3, int i) {
        String id;
        Intrinsics.checkNotNullParameter(entity, "entity");
        SearchResultParam searchResultParam = new SearchResultParam();
        searchResultParam.setKeyword(entity.LIZ());
        searchResultParam.setSearchFrom("search_sug");
        entity.LJIIIZ();
        searchResultParam.setSugType("recom_sug");
        Intrinsics.checkNotNull(searchResultParam);
        UV(searchResultParam);
        TrendingWordsClickMobEvent trendingWordsClickMobEvent = new TrendingWordsClickMobEvent();
        trendingWordsClickMobEvent.LLIIL("sug");
        trendingWordsClickMobEvent.LLF("recom_sug");
        trendingWordsClickMobEvent.LJZI(getSearchEnterFrom());
        Word wordLJI = entity.LJI();
        if (wordLJI != null) {
            id = wordLJI.getId();
        } else {
            id = null;
        }
        trendingWordsClickMobEvent.LJJIJIL(id);
        trendingWordsClickMobEvent.LJJLIIIJ(str);
        trendingWordsClickMobEvent.LJLLLLLL(str2);
        trendingWordsClickMobEvent.LJZ(str3);
        trendingWordsClickMobEvent.LLIIIZ(entity.LIZ());
        trendingWordsClickMobEvent.LLIIJLIL(Integer.valueOf(i));
        trendingWordsClickMobEvent.LJLJLJ();
        trendingWordsClickMobEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment, X.InterfaceC1164900gJJ
    public final void xy(SearchSugEntity entity, String requestId, int i, String predictId, Function1<? super SearchResultParam, Unit> function1) throws JSONException {
        SearchEnterParam searchEnterParam;
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(predictId, "predictId");
        if (ECSearchPredictAB.isOpen() && ECSearchPredictEntranceAB.isEntranceEnable("search_sug") && !SugGoodsKt.LIZJ(entity)) {
            SearchResultParam searchResultParamWV = wV(entity, requestId, function1);
            C890450Ypk.LIZ(searchResultParamWV);
            if (TextUtils.isEmpty(searchResultParamWV.getKeyword())) {
                return;
            }
            if (hW() && !TextUtils.isEmpty(searchResultParamWV.targetTab) && (searchEnterParam = searchResultParamWV.getSearchEnterParam()) != null) {
                String targetTab = searchResultParamWV.targetTab;
                Intrinsics.checkNotNullExpressionValue(targetTab, "targetTab");
                searchEnterParam.setTargetTabName(targetTab);
            }
            searchResultParamWV.setIsFromPredict(true);
            if (ECPredictPrefetchOptAB.isOpen()) {
                SearchInternal.LJIIIZ(searchResultParamWV);
                return;
            }
            SearchStateViewModel searchStateViewModelSl1 = CV().sl1();
            if (searchStateViewModelSl1 != null && searchStateViewModelSl1.hasSearchContainerCreated) {
                return;
            }
            SearchInternal.LJIIIZ(searchResultParamWV);
        }
    }
}
