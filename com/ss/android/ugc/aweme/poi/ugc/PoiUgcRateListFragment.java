package com.ss.android.ugc.aweme.poi.ugc;

import X.C041T;
import X.C0W7D;
import X.C166Q;
import X.C167H;
import X.C1909670zgY;
import X.C1910210zhQ;
import X.C1914480zoJ;
import X.C1914490zoK;
import X.C1914670zoc;
import X.C1916800zs3;
import X.C1917470zt8;
import X.C1IWJ;
import X.C220300mM;
import X.C2226408h9;
import X.C510880Jtz;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageStatusData;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.ies.ugc.aweme.dito.view.DitoToolbarData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.bean.PoiUgcSearchOption;
import com.ss.android.ugc.aweme.poi.bean.PoiUgcSearchOptionType;
import com.ss.android.ugc.aweme.poi.bean.PoiUgcSearchSortBy;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedHead;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import com.ss.android.ugc.aweme.poi.ugc.PoiUgcRateListFragment;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import com.ss.android.ugc.aweme.poi.ugc.util.PoiUgcCommentMobHelper;
import com.ss.android.ugc.aweme.poi.ui.PoiLoadingMode;
import com.ss.android.ugc.aweme.poi.ui.PoiSkinMode;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public final class PoiUgcRateListFragment extends BaseUgcRateListFragment {
    public static final /* synthetic */ int y1 = 0;
    public final Lazy b1 = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 357));
    public String g1 = "";
    public String p1 = "";
    public String u1 = "";
    public String v1 = "";
    public int x1;

    static {
        new C1914490zoK();
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.BaseUgcRateListFragment, com.bytedance.ies.ugc.aweme.dito.DefaultDitoFragment, com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/poi/ugc/PoiUgcRateListFragment";
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.BaseUgcRateListFragment, com.bytedance.ies.ugc.aweme.dito.DefaultDitoFragment, com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PoiUgcRateListFragment";
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final C1910210zhQ JV() {
        return (C1910210zhQ) this.b1.getValue();
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.BaseUgcRateListFragment, com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final List<AbsDitoPlugin> fW() {
        List<AbsDitoPlugin> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) super.fW());
        mutableList.add(new PoiUgcRateListScenePlugin());
        return mutableList;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C166Q.LIZIZ(cW());
        C1916800zs3.LIZIZ();
        C1916800zs3.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.BaseUgcRateListFragment, com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C1914480zoJ c1914480zoJ = (C1914480zoJ) this.b1.getValue();
        c1914480zoJ.getClass();
        try {
            if (C220300mM.LIZ == 2) {
                c1914480zoJ.e.cancel();
            }
            c1914480zoJ.d.clear();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.u.ada.ugc3", "relca", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.BaseUgcRateListFragment
    public final Pair<String, Object> HW() {
        String str;
        boolean z;
        HashMap<String, String> map;
        PoiBundle poiBundle = this.L0;
        if (poiBundle != null && (map = poiBundle.ugcMobParams) != null) {
            str = map.get("first_landing_tab");
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(this.g1) && !Intrinsics.areEqual(str, this.g1)) {
            z = false;
        } else {
            z = true;
        }
        return TuplesKt.to("default_status_view", new DitoPageStatusData(false, "", "", "", "", null, PoiLoadingMode.LOCAL_LIFE_FULL_SCREEN.getMode(), PoiSkinMode.FORCE_WHITE.getMode(), z));
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.BaseUgcRateListFragment, com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final void CV(C1909670zgY requestBean) {
        Intrinsics.checkNotNullParameter(requestBean, "requestBean");
        super.CV(requestBean);
        C166Q.LIZLLL(cW());
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.BaseUgcRateListFragment
    public final Map<String, Object> GW(PoiBundle poiBundle) {
        String string;
        Bundle arguments = getArguments();
        String string2 = null;
        String str = "";
        if (arguments != null) {
            string = arguments.getString("module_type", "");
        } else {
            string = null;
        }
        this.g1 = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("rate_tab_type", "");
        }
        this.p1 = string2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str2 = this.u1;
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("poi_id", str2);
        String str3 = this.v1;
        if (str3 == null) {
            str3 = "";
        }
        linkedHashMap.put("brand_id", str3);
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.disableHtmlEscaping();
        linkedHashMap.put("search_options", GsonProtectorUtils.toJson(gsonBuilder.create(), new PoiUgcSearchOption[]{this.V}));
        String str4 = this.g1;
        if (str4 == null) {
            str4 = "";
        }
        linkedHashMap.put("module_type", str4);
        String str5 = this.p1;
        if (str5 != null) {
            str = str5;
        }
        linkedHashMap.put("rate_tab_type", str);
        linkedHashMap.putAll(C1914670zoc.LIZ(poiBundle));
        return linkedHashMap;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final void BV(C1909670zgY requestBean) throws JSONException {
        String str;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Long lValueOf;
        C2226408h9 c2226408h9;
        DitoUgcRateListActivity ditoUgcRateListActivity;
        C1IWJ c1iwj;
        String strLIZ;
        C1IWJ c1iwj2;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(requestBean, "requestBean");
        super.BV(requestBean);
        PoiBundle poiBundle = this.L0;
        String strLIZ2 = null;
        if (poiBundle != null) {
            str = poiBundle.locateRateId;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "") && (recyclerView = this.l) != null) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0zc0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    Long itemId;
                    String str2;
                    RecyclerView.LayoutManager layoutManager;
                    C1910320zhb c1910320zhb;
                    PoiUgcRateListFragment poiUgcRateListFragment;
                    PoiBundle poiBundle2;
                    DitoNode ditoNode;
                    JsonObject jsonObject;
                    String asString;
                    JsonObject asJsonObject;
                    JsonObject asJsonObject2;
                    JsonPrimitive asJsonPrimitive;
                    JsonPrimitive asJsonPrimitive2;
                    String asString2;
                    StaggeredGridLayoutManager staggeredGridLayoutManager;
                    List<BaseDitoModel<?>> listLJFF = DitoExtUtilsKt.LJFF(this.a.cW());
                    PoiUgcRateListFragment poiUgcRateListFragment2 = this.a;
                    int i = 0;
                    for (BaseDitoModel<?> baseDitoModel : listLJFF) {
                        if (baseDitoModel instanceof C1909120zff) {
                            PoiUgcFeedItem poiUgcFeedItem = (PoiUgcFeedItem) baseDitoModel.LIZJ();
                            if (poiUgcFeedItem != null) {
                                itemId = poiUgcFeedItem.getItemId();
                            } else {
                                itemId = null;
                            }
                            String strValueOf = String.valueOf(itemId);
                            PoiBundle poiBundle3 = poiUgcRateListFragment2.L0;
                            if (poiBundle3 != null) {
                                str2 = poiBundle3.locateRateId;
                            } else {
                                str2 = null;
                            }
                            if (Intrinsics.areEqual(strValueOf, str2)) {
                                if (i != -1) {
                                    RecyclerView recyclerView2 = this.a.l;
                                    if (recyclerView2 != null) {
                                        layoutManager = recyclerView2.getLayoutManager();
                                    } else {
                                        layoutManager = null;
                                    }
                                    if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null) {
                                        staggeredGridLayoutManager.scrollToPositionWithOffset(i, DimensUtilKt.LIZ(44));
                                    }
                                    MutableLiveData mutableLiveDataLJJJJZ = this.a.OV().LJJJJZ(1, "live_data_comment_header");
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("force_show_status", 3);
                                    mutableLiveDataLJJJJZ.setValue(jSONObject);
                                    PoiBundle poiBundle4 = this.a.L0;
                                    if (poiBundle4 != null && poiBundle4.ugcSceneType == UgcSceneType.POI_UGC_LIST.getValue() && C1906840zbz.LIZ(this.a.cW())) {
                                        C1910320zhb c1910320zhb2 = (C1910320zhb) ((LinkedHashMap) this.a.cW().q).get("poi_ugc_score_view_lynx");
                                        if (((c1910320zhb2 != null && c1910320zhb2.LIZ != null) || ((c1910320zhb = (C1910320zhb) ((LinkedHashMap) this.a.cW().q).get("poi_ugc_score_view")) != null && c1910320zhb.LIZ != null)) && (poiBundle2 = (poiUgcRateListFragment = this.a).L0) != null && poiBundle2.ugcSceneType == UgcSceneType.POI_UGC_LIST.getValue()) {
                                            try {
                                                C1910320zhb c1910320zhb3 = (C1910320zhb) ((LinkedHashMap) poiUgcRateListFragment.cW().q).get("comment_center_toolbar");
                                                if (c1910320zhb3 != null && (ditoNode = c1910320zhb3.LIZ) != null) {
                                                    C1279410jI0 data = ditoNode.getData();
                                                    if (data != null) {
                                                        jsonObject = data.LIZ;
                                                        if (jsonObject != null) {
                                                            JsonObject asJsonObject3 = jsonObject.getAsJsonObject("bizParams");
                                                            if (asJsonObject3 != null && (asJsonPrimitive2 = asJsonObject3.getAsJsonPrimitive("change_bg")) != null && (asString2 = asJsonPrimitive2.getAsString()) != null) {
                                                                jsonObject.addProperty("backGround", asString2);
                                                            } else if (jsonObject != null) {
                                                            }
                                                            JsonArray asJsonArray = jsonObject.getAsJsonArray("rightContainer");
                                                            if (asJsonArray != null) {
                                                                Iterator<JsonElement> it = asJsonArray.iterator();
                                                                while (it.hasNext()) {
                                                                    JsonObject asJsonObject4 = it.next().getAsJsonObject();
                                                                    if (asJsonObject4 != null && (asJsonPrimitive = asJsonObject4.getAsJsonPrimitive("clickEvent")) != null) {
                                                                        asString = asJsonPrimitive.getAsString();
                                                                    } else {
                                                                        asString = null;
                                                                    }
                                                                    if (Intrinsics.areEqual(asString, "enter_rate_center") && (asJsonObject = asJsonObject4.getAsJsonObject("icon")) != null && asJsonObject3 != null && (asJsonObject2 = asJsonObject3.getAsJsonObject("change_rate_center")) != null) {
                                                                        asJsonObject.add("imageUrl", asJsonObject2);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        jsonObject = null;
                                                    }
                                                    ditoNode.setRawData(poiUgcRateListFragment.cW().n.fromJson((JsonElement) jsonObject, DitoToolbarData.class));
                                                }
                                                poiUgcRateListFragment.OV().LJJJJZ(1, "dito_toolbar_update").setValue(new JSONObject());
                                                Result.m1866constructorimpl(Unit.INSTANCE);
                                                return;
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.u.poi151", "utoo2fosco", "java/lang/Throwable", ProfileManager.VERSION);
                                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                                return;
                                            }
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                        i++;
                    }
                }
            });
        }
        MutableLiveData mutableLiveDataLJJJJZ = OV().LJJJJZ(1, "init_select_tag");
        JSONObject jSONObject = new JSONObject();
        PoiUgcSearchOption poiUgcSearchOption = this.V;
        if (poiUgcSearchOption != null) {
            numValueOf = Integer.valueOf(poiUgcSearchOption.getOptionType());
        } else {
            numValueOf = null;
        }
        jSONObject.put("option_type", numValueOf);
        PoiUgcSearchOption poiUgcSearchOption2 = this.V;
        if (poiUgcSearchOption2 != null) {
            numValueOf2 = Integer.valueOf(poiUgcSearchOption2.getSortBy());
        } else {
            numValueOf2 = null;
        }
        jSONObject.put("sort_by", numValueOf2);
        PoiUgcSearchOption poiUgcSearchOption3 = this.V;
        if (poiUgcSearchOption3 != null) {
            numValueOf3 = Integer.valueOf(poiUgcSearchOption3.getFilterBy());
        } else {
            numValueOf3 = null;
        }
        jSONObject.put("filter_by", numValueOf3);
        PoiUgcSearchOption poiUgcSearchOption4 = this.V;
        if (poiUgcSearchOption4 != null) {
            lValueOf = Long.valueOf(poiUgcSearchOption4.getImpressionId());
        } else {
            lValueOf = null;
        }
        jSONObject.put("impression_id", lValueOf);
        mutableLiveDataLJJJJZ.setValue(jSONObject);
        Object obj = cW().z.get("skin_style");
        if (obj instanceof C2226408h9) {
            c2226408h9 = (C2226408h9) obj;
            if (c2226408h9 != null && (c1iwj2 = c2226408h9.LIZJ) != null) {
                strLIZ2 = c1iwj2.LIZ();
            }
        } else {
            c2226408h9 = null;
        }
        if (!TextUtils.isEmpty(strLIZ2)) {
            FragmentActivity activity = getActivity();
            if ((activity instanceof DitoUgcRateListActivity) && (ditoUgcRateListActivity = (DitoUgcRateListActivity) activity) != null && c2226408h9 != null && (c1iwj = c2226408h9.LIZJ) != null && (strLIZ = c1iwj.LIZ()) != null) {
                ImmersionBar immersionBarWith = ImmersionBar.with(ditoUgcRateListActivity);
                immersionBarWith.statusBarColor(strLIZ);
                immersionBarWith.statusBarDarkFont(true);
                immersionBarWith.init();
                View viewFindViewById = ditoUgcRateListActivity.findViewById(R.id._0tz_res_0x7f0aae9a);
                if (viewFindViewById != null) {
                    viewFindViewById.setBackgroundColor(C0W7D.LIZ(strLIZ));
                }
                View view = ditoUgcRateListActivity.e;
                if (view != null) {
                    view.setBackgroundColor(C0W7D.LIZ(strLIZ));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.ugc.BaseUgcRateListFragment, com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final void oW(Bundle bundle) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        HashMap<String, String> map;
        String str6;
        HashMap<String, String> map2;
        HashMap<String, String> map3;
        HashMap<String, String> map4;
        HashMap<String, String> map5;
        PoiBundle poiBundle;
        String str7;
        String str8;
        String str9;
        PoiUgcSearchOption poiUgcSearchOption;
        boolean z;
        String str10;
        HashMap<String, String> map6;
        String str11;
        HashMap<String, String> map7;
        super.oW(bundle);
        Bundle arguments = getArguments();
        String str12 = "";
        if (arguments != null) {
            this.u1 = arguments.getString("poi_id");
            this.v1 = arguments.getString("brand_id");
            Serializable serializable = arguments.getSerializable("poi_bundle");
            if (serializable instanceof PoiBundle) {
                poiBundle = (PoiBundle) serializable;
            } else {
                poiBundle = null;
            }
            this.L0 = poiBundle;
            if (poiBundle != null) {
                poiBundle.poiId = this.u1;
            }
            cW().z.put("dito_argument", arguments);
            ConcurrentHashMap<String, String> concurrentHashMap = cW().y;
            String string = arguments.getString("dito_trace_session_id");
            if (string == null) {
                string = C167H.LIZJ();
            }
            concurrentHashMap.put("dito_trace_session_id", string);
            PoiBundle poiBundle2 = this.L0;
            if (poiBundle2 == null || (str7 = poiBundle2.poiId) == null) {
                str7 = "";
            }
            concurrentHashMap.put("poi_id", str7);
            PoiBundle poiBundle3 = this.L0;
            if (poiBundle3 == null || (map7 = poiBundle3.ugcMobParams) == null || (str8 = map7.get("enter_from")) == null) {
                str8 = "";
            }
            concurrentHashMap.put("enter_from", str8);
            PoiBundle poiBundle4 = this.L0;
            if (poiBundle4 == null || (str9 = poiBundle4.backendType) == null) {
                str9 = "";
            }
            concurrentHashMap.put("poi_backend_type", str9);
            concurrentHashMap.put("is_location_permission_open", String.valueOf(((Boolean) this.P0.getValue()).booleanValue()));
            for (Map.Entry entry : ((LinkedHashMap) GW(this.L0)).entrySet()) {
                concurrentHashMap.put(entry.getKey(), entry.getValue().toString());
            }
            PoiBundle poiBundle5 = this.L0;
            if (poiBundle5 != null) {
                cW().z.put("poi_bundle", poiBundle5);
            }
            Serializable serializable2 = arguments.getSerializable("key_search_option");
            if (!(serializable2 instanceof PoiUgcSearchOption) || (poiUgcSearchOption = (PoiUgcSearchOption) serializable2) == null) {
                poiUgcSearchOption = new PoiUgcSearchOption(PoiUgcSearchOptionType.SORT_BY.getValue(), PoiUgcSearchSortBy.SERVER_DEFAULT.getValue(), 0, 0L);
            }
            this.V = poiUgcSearchOption;
            PoiBundle poiBundle6 = this.L0;
            if (poiBundle6 != null && poiBundle6.ugcSceneType == UgcSceneType.SPU_UGC_LIST.getValue()) {
                z = true;
            } else {
                z = false;
            }
            String str13 = "poi_page";
            if (z) {
                PoiBundle poiBundle7 = this.L0;
                if (poiBundle7 != null && (map6 = poiBundle7.ugcMobParams) != null && (str11 = map6.get("detail_enter_page")) != null) {
                    str13 = str11;
                }
                cW().z.put("loading_mob_params", MapsKt__MapsKt.mapOf(TuplesKt.to("detail_enter_page", str13), TuplesKt.to("enter_method", "project_detail_rate")));
            } else {
                ConcurrentHashMap<String, Object> concurrentHashMap2 = cW().z;
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("enter_from", "poi_page");
                PoiBundle poiBundle8 = this.L0;
                if (poiBundle8 == null || (str10 = poiBundle8.from) == null) {
                    str10 = "";
                }
                pairArr[1] = TuplesKt.to("poi_enter_page", str10);
                pairArr[2] = TuplesKt.to("enter_method", "poi_rate_all");
                concurrentHashMap2.put("loading_mob_params", MapsKt__MapsKt.mapOf(pairArr));
            }
        }
        Map<String, String> mapLIZLLL = C1917470zt8.LIZLLL(cW());
        PoiBundle poiBundle9 = this.L0;
        if (poiBundle9 == null || (str = poiBundle9.enterId) == null) {
            str = "";
        }
        mapLIZLLL.put("poi_enter_id", str);
        PoiBundle poiBundle10 = this.L0;
        if (poiBundle10 == null || (map5 = poiBundle10.ugcMobParams) == null || (str2 = map5.get("poi_enter_page")) == null) {
            str2 = "";
        }
        mapLIZLLL.put("poi_enter_page", str2);
        PoiBundle poiBundle11 = this.L0;
        if (poiBundle11 == null || (map4 = poiBundle11.ugcMobParams) == null || (str3 = map4.get("enter_from_merge")) == null) {
            str3 = "";
        }
        mapLIZLLL.put("enter_from_merge", str3);
        PoiBundle poiBundle12 = this.L0;
        if (poiBundle12 == null || (map3 = poiBundle12.ugcMobParams) == null || (str4 = map3.get("personal_enter_page")) == null) {
            str4 = "";
        }
        mapLIZLLL.put("personal_enter_page", str4);
        PoiBundle poiBundle13 = this.L0;
        if (poiBundle13 == null || (map2 = poiBundle13.ugcMobParams) == null || (str5 = map2.get("poi_enter_method")) == null) {
            str5 = "";
        }
        mapLIZLLL.put("poi_enter_method", str5);
        PoiBundle poiBundle14 = this.L0;
        if (poiBundle14 != null && (map = poiBundle14.ugcMobParams) != null && (str6 = map.get("personal_enter_method")) != null) {
            str12 = str6;
        }
        mapLIZLLL.put("personal_enter_method", str12);
        OV().LJJJJZ(1, "data_more_empty").observe(this, new C510880Jtz(new ALambdaS921S0100000_37(this, 427)));
        PoiBundle poiBundle15 = this.L0;
        if (poiBundle15 != null && poiBundle15.ugcSceneType == UgcSceneType.SPU_UGC_LIST.getValue()) {
            cW().g.LJJIJIIJI().observe(this, new Observer() { // from class: X.0zeg
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    String content;
                    PoiUgcFeedItem poiUgcFeedItemLIZJ;
                    Aweme awemeInfo;
                    List<UrlModel> images;
                    C1908530zei c1908530zei = (C1908530zei) obj;
                    if (Intrinsics.areEqual(c1908530zei.LIZ, "REQUEST_COMPLETE")) {
                        if (Intrinsics.areEqual(c1908530zei.LIZLLL.LJFF, "main")) {
                            PoiUgcRateListFragment poiUgcRateListFragment = this.a;
                            List<BaseDitoModel<?>> listLJFF = DitoExtUtilsKt.LJFF(poiUgcRateListFragment.cW());
                            ArrayList arrayList = new ArrayList();
                            for (T t2 : listLJFF) {
                                if (t2 instanceof C1909120zff) {
                                    arrayList.add(t2);
                                }
                            }
                            poiUgcRateListFragment.x1 = arrayList.size();
                            return;
                        }
                        if (Intrinsics.areEqual(c1908530zei.LIZLLL.LJFF, "ugc_feeds")) {
                            PoiUgcRateListFragment poiUgcRateListFragment2 = this.a;
                            if (poiUgcRateListFragment2.x1 > 0 && Intrinsics.areEqual(poiUgcRateListFragment2.cW().z.get("has_click_folded_load_more"), Boolean.TRUE)) {
                                try {
                                    List<BaseDitoModel<?>> listLJFF2 = DitoExtUtilsKt.LJFF(this.a.cW());
                                    ArrayList arrayList2 = new ArrayList();
                                    for (T t3 : listLJFF2) {
                                        if (t3 instanceof C1909120zff) {
                                            arrayList2.add(t3);
                                        }
                                    }
                                    List<C1909120zff> listSubList = arrayList2.subList(this.a.x1, arrayList2.size());
                                    if (!(listSubList instanceof Collection) || !listSubList.isEmpty()) {
                                        for (C1909120zff c1909120zff : listSubList) {
                                            PoiUgcFeedItem poiUgcFeedItemLIZJ2 = c1909120zff.LIZJ();
                                            String aid = null;
                                            if (poiUgcFeedItemLIZJ2 != null) {
                                                content = poiUgcFeedItemLIZJ2.getContent();
                                            } else {
                                                content = null;
                                            }
                                            if (!C041T.LIZ(content) && ((poiUgcFeedItemLIZJ = c1909120zff.LIZJ()) == null || (images = poiUgcFeedItemLIZJ.getImages()) == null || !(!images.isEmpty()))) {
                                                PoiUgcFeedItem poiUgcFeedItemLIZJ3 = c1909120zff.LIZJ();
                                                if (poiUgcFeedItemLIZJ3 != null && (awemeInfo = poiUgcFeedItemLIZJ3.getAwemeInfo()) != null) {
                                                    aid = awemeInfo.getAid();
                                                }
                                                if (C041T.LIZ(aid)) {
                                                }
                                            }
                                            DitoViewModel ditoViewModelCW = this.a.cW();
                                            PoiUgcRateListFragment poiUgcRateListFragment3 = this.a;
                                            PoiUgcCommentMobHelper.LJ(ditoViewModelCW, poiUgcRateListFragment3.V, poiUgcRateListFragment3.L0, poiUgcRateListFragment3.u1, poiUgcRateListFragment3.g1);
                                        }
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.u.PoiUgcRateListFragment$onDitoCreate$2", "ocha1", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                this.a.cW().z.remove("has_click_folded_load_more");
                            }
                        }
                    }
                }
            });
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String stringExtra;
        Intent intent;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        OV().LJJJJZ(1, "MEMORY_UGC_TAG").observe(this, new C510880Jtz(new ALambdaS921S0100000_37(this, 428)));
        RecyclerView recyclerView = this.l;
        if (recyclerView != null) {
            BaseDitoModel<PoiUgcFeedHead> baseDitoModel = new BaseDitoModel<PoiUgcFeedHead>(this) { // from class: X.0zgk
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(new DitoViewModel(this), new C1910320zhb(new DitoNode("component", "poi_detail_comment_header", false, "refresh", false, null, 1, null, null, null, null, false, null, null, null, null, null, null), "poi_detail_comment_header_mock", (C1910320zhb) null, 12));
                    Intrinsics.checkNotNullParameter(this, "fragment");
                }
            };
            BaseDitoModel<PoiUgcFeedItem> baseDitoModel2 = new BaseDitoModel<PoiUgcFeedItem>(this) { // from class: X.0zgl
                {
                    Intrinsics.checkNotNullParameter(this, "fragment");
                    DitoViewModel ditoViewModel = new DitoViewModel(this);
                    DitoNode ditoNode = new DitoNode("component", "poi_detail_comment_cell", false, "refresh", false, null, 1, null, null, null, null, false, null, null, null, null, null, null);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("poi_detail_comment_cell_mock_");
                    sb.append(System.nanoTime());
                    super(ditoViewModel, new C1910320zhb(ditoNode, StringBuilderCache.release(sb), (C1910320zhb) null, 12));
                }
            };
            ((C1914480zoJ) this.b1.getValue()).LLLLL(recyclerView, cW().h.LIZLLL(baseDitoModel), 1);
            ((C1914480zoJ) this.b1.getValue()).LLLLL(recyclerView, cW().h.LIZLLL(baseDitoModel2), 3);
        }
        FragmentActivity activity = getActivity();
        if (activity == null || (intent = activity.getIntent()) == null || (stringExtra = intent.getStringExtra("default_route_url")) == null) {
            stringExtra = "";
        }
        if (C041T.LIZ(stringExtra)) {
            SmartRouter.buildRoute(getContext(), stringExtra).open();
        }
    }
}
