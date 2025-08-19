package com.ss.android.ugc.aweme.poi.ugc;

import X.C1001050c32;
import X.C1015880cQx;
import X.C1042430d7m;
import X.C1046100dDh;
import X.C1488660ojV;
import X.C167H;
import X.C1909670zgY;
import X.InterfaceC1057810dWa;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.poi.bean.PoiUgcSearchOption;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment;
import com.ss.android.ugc.aweme.poi.model.TagRateAggInfo;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class CommentTabUgcRateListFragment extends BaseUgcRateListFragment implements InterfaceC1057810dWa {
    public static final /* synthetic */ int b2 = 0;
    public String C1 = "";
    public String H1 = "";
    public String L1 = "";
    public String P1 = "";
    public boolean T1;
    public boolean V1;
    public ICommentListPageContainer b1;
    public boolean g1;
    public boolean p1;
    public Aweme u1;
    public PoiStruct v1;
    public PoiTradeGoodsLifeComment x1;
    public TagRateAggInfo y1;

    @Override // com.ss.android.ugc.aweme.poi.ugc.BaseUgcRateListFragment, com.bytedance.ies.ugc.aweme.dito.DefaultDitoFragment, com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/poi/ugc/CommentTabUgcRateListFragment";
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.BaseUgcRateListFragment, com.bytedance.ies.ugc.aweme.dito.DefaultDitoFragment, com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CommentTabUgcRateListFragment";
    }

    @Override // X.InterfaceC1057810dWa
    public final void onCommentPageDismiss(Activity activity, String clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
    }

    @Override // X.InterfaceC1057810dWa
    public final void onCommentPageScreenStateChange(boolean z) {
    }

    @Override // X.InterfaceC1057810dWa
    public final RecyclerView provideScrollView() {
        return this.l;
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.BaseUgcRateListFragment, com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.BaseUgcRateListFragment, com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final List<AbsDitoPlugin> fW() {
        List<AbsDitoPlugin> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) super.fW());
        mutableList.add(new CommentTabUgcRateListScenePlugin());
        return mutableList;
    }

    public final boolean JW() {
        long commentCount;
        TagRateAggInfo tagRateAggInfo;
        Integer showTagRateTab;
        AwemeStatistics statistics;
        Aweme aweme = this.u1;
        if (aweme != null && (statistics = aweme.getStatistics()) != null) {
            commentCount = statistics.getCommentCount();
        } else {
            commentCount = 0;
        }
        if (commentCount > 0 || (tagRateAggInfo = this.y1) == null || (showTagRateTab = tagRateAggInfo.getShowTagRateTab()) == null || showTagRateTab.intValue() != 1) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1057810dWa
    public final String getTabDisplayTitle() {
        String tagRateTypeText;
        long jLongValue;
        Long totalCount;
        StringBuilder sb = StringBuilderCache.get();
        TagRateAggInfo tagRateAggInfo = this.y1;
        if (tagRateAggInfo != null) {
            tagRateTypeText = tagRateAggInfo.getTagRateTypeText();
        } else {
            tagRateTypeText = null;
        }
        sb.append(tagRateTypeText);
        sb.append(' ');
        TagRateAggInfo tagRateAggInfo2 = this.y1;
        if (tagRateAggInfo2 != null && (totalCount = tagRateAggInfo2.getTotalCount()) != null) {
            jLongValue = totalCount.longValue();
        } else {
            jLongValue = 0;
        }
        sb.append((Object) C1042430d7m.LIZ(jLongValue));
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.BaseUgcRateListFragment, com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final void sW() throws JSONException {
        if (this.g1 && !this.p1 && getUserVisibleHint()) {
            MutableLiveData mutableLiveDataLJJJJZ = OV().LJJJJZ(1, "key_is_visible_to_user");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("visible", true);
            mutableLiveDataLJJJJZ.setValue(jSONObject);
            AV();
            super.sW();
        }
    }

    public final EventMapBuilder IW() {
        String tagRateTypeText;
        String str;
        String str2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        TagRateAggInfo tagRateAggInfo = this.y1;
        if (tagRateAggInfo != null) {
            tagRateTypeText = tagRateAggInfo.getTagRateTypeText();
        } else {
            tagRateTypeText = null;
        }
        eventMapBuilderNewBuilder.appendParam("tab_name", tagRateTypeText);
        String str3 = this.C1;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", str3);
        String str5 = this.H1;
        if (str5 == null) {
            str5 = "";
        }
        eventMapBuilderNewBuilder.appendParam("product_id", str5);
        if (JW()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_landing", str);
        String str6 = this.P1;
        if (str6 == null) {
            str6 = "";
        }
        eventMapBuilderNewBuilder.appendParam("from_group_id", str6);
        PoiBundle poiBundle = this.L0;
        if (poiBundle != null && (str2 = poiBundle.enterId) != null) {
            str4 = str2;
        }
        eventMapBuilderNewBuilder.appendParam("comment_tab_enter_id", str4);
        return eventMapBuilderNewBuilder;
    }

    public final void KW() {
        Set set;
        Object obj = cW().z.get("uniqueIdSet");
        if (TypeIntrinsics.isMutableSet(obj) && (set = (Set) obj) != null) {
            set.clear();
        }
        ConcurrentHashMap<String, Object> concurrentHashMap = cW().z;
        Boolean bool = Boolean.FALSE;
        concurrentHashMap.put("has_user_scroll", bool);
        cW().z.put("isSlideDownReportOpen", bool);
        TagRateAggInfo tagRateAggInfo = this.y1;
        if (tagRateAggInfo != null) {
            cW().z.put("key_tag_rate_agg_info", tagRateAggInfo);
        }
        this.T1 = false;
        this.V1 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LW() {
        String tagRateTypeText;
        String str;
        String backendTypeCode;
        PoiBundle poiBundle = this.L0;
        if (poiBundle == null) {
            poiBundle = new PoiBundle();
        }
        this.L0 = poiBundle;
        poiBundle.ugcSceneType = UgcSceneType.LIFE_VIDEO.getValue();
        poiBundle.from = "video_comment_tab";
        String strLIZJ = C167H.LIZJ();
        poiBundle.sessionId = strLIZJ;
        poiBundle.enterId = strLIZJ;
        poiBundle.poiId = this.C1;
        HashMap<String, String> map = new HashMap<>();
        map.put("enter_from", "video_comment_tab");
        String str2 = this.C1;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        map.put("poi_id", str2);
        String str4 = this.H1;
        if (str4 == null) {
            str4 = "";
        }
        map.put("product_id", str4);
        TagRateAggInfo tagRateAggInfo = this.y1;
        if (tagRateAggInfo == null || (tagRateTypeText = tagRateAggInfo.getTagRateTypeText()) == null) {
            tagRateTypeText = "";
        }
        map.put("tab_name", tagRateTypeText);
        String str5 = this.P1;
        if (str5 == null) {
            str5 = "";
        }
        map.put("from_group_id", str5);
        String str6 = this.P1;
        if (str6 == null) {
            str6 = "";
        }
        map.put("group_id", str6);
        String str7 = poiBundle.enterId;
        if (str7 == null) {
            str7 = "";
        }
        map.put("comment_tab_enter_id", str7);
        map.put("page_name", "poi_comment_list_page");
        poiBundle.ugcMobParams = map;
        cW().z.put("poi_bundle", poiBundle);
        ConcurrentHashMap<String, String> concurrentHashMap = cW().y;
        concurrentHashMap.put("dito_trace_session_id", poiBundle.enterId);
        String str8 = this.C1;
        if (str8 == null) {
            str8 = "";
        }
        concurrentHashMap.put("poi_id", str8);
        HashMap<String, String> map2 = poiBundle.ugcMobParams;
        if (map2 == null || (str = map2.get("enter_from")) == null) {
            str = "";
        }
        concurrentHashMap.put("enter_from", str);
        PoiStruct poiStruct = this.v1;
        if (poiStruct != null && (backendTypeCode = poiStruct.getBackendTypeCode()) != null) {
            str3 = backendTypeCode;
        }
        concurrentHashMap.put("poi_backend_type", str3);
        concurrentHashMap.put("is_location_permission_open", String.valueOf(((Boolean) this.P0.getValue()).booleanValue()));
        for (Map.Entry entry : ((LinkedHashMap) GW(poiBundle)).entrySet()) {
            concurrentHashMap.put(entry.getKey(), entry.getValue().toString());
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.BaseUgcRateListFragment, com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final void oW(Bundle bundle) {
        super.oW(bundle);
    }

    @Override // X.InterfaceC1057810dWa
    public final void setCommentListPageContainer(ICommentListPageContainer commentListPageContainer) {
        Intrinsics.checkNotNullParameter(commentListPageContainer, "commentListPageContainer");
        this.b1 = commentListPageContainer;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final void BV(C1909670zgY requestBean) {
        Intrinsics.checkNotNullParameter(requestBean, "requestBean");
        super.BV(requestBean);
        this.p1 = true;
    }

    @Subscribe
    public final void onEvent(C1046100dDh changedEvent) {
        String aid;
        Intrinsics.checkNotNullParameter(changedEvent, "changedEvent");
        String str = changedEvent.LIZ;
        Aweme aweme = this.u1;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(str, aid)) {
            RecyclerView recyclerView = this.l;
            if (recyclerView != null) {
                recyclerView.scrollToPosition(0);
            }
            LW();
            KW();
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) throws JSONException {
        super.setUserVisibleHint(z);
        if (z) {
            sW();
            return;
        }
        MutableLiveData mutableLiveDataLJJJJZ = OV().LJJJJZ(1, "key_is_visible_to_user");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("visible", false);
        mutableLiveDataLJJJJZ.setValue(jSONObject);
    }

    @Override // X.InterfaceC1057810dWa
    public final void onTabSelected(String str) {
        String str2;
        if (!this.T1) {
            if (JW()) {
                str2 = "landing";
            } else {
                str2 = str;
            }
            C1015880cQx c1015880cQxLIZIZ = new C1001050c32(null).LIZIZ().LIZIZ(AFLambdaS401S0000000_42.get$arr$(98));
            EventMapBuilder eventMapBuilderIW = IW();
            eventMapBuilderIW.appendParam("enter_method", str2);
            Map<String, String> mapBuilder = eventMapBuilderIW.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            c1015880cQxLIZIZ.LIZLLL("show_poi_video_comment_tab", mapBuilder);
            this.T1 = true;
        }
        if (Intrinsics.areEqual(str, "click_tab")) {
            C1015880cQx c1015880cQxLIZIZ2 = new C1001050c32(null).LIZIZ().LIZIZ(AFLambdaS401S0000000_42.get$arr$(99));
            Map<String, String> mapBuilder2 = IW().builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
            c1015880cQxLIZIZ2.LIZLLL("click_poi_video_comment_tab_entrance", mapBuilder2);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.ugc.BaseUgcRateListFragment
    public final Map<String, Object> GW(PoiBundle poiBundle) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("scene_type", Integer.valueOf(UgcSceneType.LIFE_VIDEO.getValue()));
        String str2 = this.L1;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("module_type", str2);
        String str4 = this.C1;
        if (str4 == null) {
            str4 = "";
        }
        linkedHashMap.put("poi_id", str4);
        String str5 = this.H1;
        if (str5 == null) {
            str5 = "";
        }
        linkedHashMap.put("spu_id", str5);
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.disableHtmlEscaping();
        String json = GsonProtectorUtils.toJson(gsonBuilder.create(), new PoiUgcSearchOption[]{this.V});
        Intrinsics.checkNotNull(json);
        linkedHashMap.put("search_options", json);
        linkedHashMap.put("location_permission", String.valueOf(((Boolean) this.P0.getValue()).booleanValue()));
        String str6 = this.P1;
        if (str6 == null) {
            str6 = "";
        }
        linkedHashMap.put("enter_item_id", str6);
        if (poiBundle != null && (str = poiBundle.from) != null) {
            str3 = str;
        }
        linkedHashMap.put("enter_from", str3);
        linkedHashMap.put("show_rate_digg_hint", Integer.valueOf(!C1488660ojV.LIZIZ() ? 1 : 0));
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0105  */
    @Override // X.InterfaceC1057810dWa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCommentRootChange(com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r8) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.ugc.CommentTabUgcRateListFragment.onCommentRootChange(com.ss.android.ugc.aweme.comment.root.CommentRoot):void");
    }

    @Override // X.InterfaceC1057810dWa
    public final void onPageParamChange(VideoCommentPageParam videoCommentPageParam, boolean z) {
        if (z && videoCommentPageParam != null && videoCommentPageParam.getLocatePageType() == 8) {
            sW();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.g1 = true;
        EventBusWrapper.register(this);
        cW().z.put("empty_list_load_more_should_show", Boolean.TRUE);
    }

    @Override // X.InterfaceC1057810dWa
    public final void onCommentPageShow(Activity activity, Integer num) {
        if (!this.V1) {
            C1015880cQx c1015880cQxLIZIZ = new C1001050c32(null).LIZIZ().LIZIZ(AFLambdaS401S0000000_42.get$arr$(97));
            Map<String, String> mapBuilder = IW().builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            c1015880cQxLIZIZ.LIZLLL("show_poi_video_comment_tab_entrance", mapBuilder);
            this.V1 = true;
        }
        cW().z.put("key_has_toast", Boolean.FALSE);
    }
}
