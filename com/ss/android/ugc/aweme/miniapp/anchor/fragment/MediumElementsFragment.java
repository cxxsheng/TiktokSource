package com.ss.android.ugc.aweme.miniapp.anchor.fragment;

import X.C1339250kqW;
import X.C16YH;
import X.InterfaceC2168608Uv;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.discover.adapter.LoadMoreAdapter;
import com.ss.android.ugc.aweme.miniapp.anchor.adapter.MediumElementAdapter;
import com.ss.android.ugc.aweme.miniapp.anchor.adapter.OnItemClickListener;
import com.ss.android.ugc.aweme.miniapp.anchor.model.ElementRecommendModel;
import com.ss.android.ugc.aweme.miniapp.anchor.model.MediumRecommendModel;
import com.ss.android.ugc.aweme.miniapp.anchor.response.MediumRecommendListResponse;
import com.ss.android.ugc.aweme.miniapp.anchor.response.model.MediumInfo;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class MediumElementsFragment extends MoreElementsFragment<MediumInfo, RecyclerView.ViewHolder> implements OnItemClickListener<MediumInfo>, InterfaceC2168608Uv {
    public ElementRecommendModel<MediumInfo, MediumRecommendListResponse> k;

    @Override // com.ss.android.ugc.aweme.miniapp.anchor.fragment.MoreElementsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/miniapp/anchor/fragment/MediumElementsFragment";
    }

    @Override // com.ss.android.ugc.aweme.miniapp.anchor.fragment.MoreElementsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MediumElementsFragment";
    }

    @Override // com.ss.android.ugc.aweme.miniapp.anchor.fragment.MoreElementsFragment
    public final void initPresenter() {
        this.j = new BaseListPresenter();
        this.k = new MediumRecommendModel();
        this.j.LJJ(this);
        this.j.bindModel(this.k);
    }

    @Override // com.ss.android.ugc.aweme.miniapp.anchor.fragment.MoreElementsFragment
    public final void initView() {
        super.initView();
        this.c.setText("抖音影视综艺");
        this.d.setText("搜索影视综艺");
    }

    @Override // com.ss.android.ugc.aweme.miniapp.anchor.fragment.MoreElementsFragment
    public final void initRecyclerView() {
        super.initRecyclerView();
        MediumElementAdapter mediumElementAdapter = new MediumElementAdapter();
        this.g = mediumElementAdapter;
        mediumElementAdapter.b = this;
        Intrinsics.checkNotNull(mediumElementAdapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.miniapp.anchor.adapter.MediumElementAdapter");
        mediumElementAdapter.c = this;
        LoadMoreAdapter loadMoreAdapterLLLLIL = LoadMoreAdapter.LLLLIL(this.g, null);
        this.h = loadMoreAdapterLLLLIL;
        this.f.setAdapter(loadMoreAdapterLLLLIL);
    }

    @Override // com.ss.android.ugc.aweme.miniapp.anchor.adapter.OnItemClickListener
    public final void eH(MediumInfo mediumInfo) {
        MediumInfo mediumInfo2 = mediumInfo;
        if (mediumInfo2 != null) {
            String strLIZIZ = C1339250kqW.LIZIZ();
            String id = mediumInfo2.getId();
            String str = "";
            if (id == null) {
                id = "";
            }
            C1339250kqW.LIZLLL(strLIZIZ, id, "video_post_page");
            String id2 = mediumInfo2.getId();
            if (id2 != null) {
                str = id2;
            }
            C1339250kqW.LJ(str);
        }
    }

    @Override // X.InterfaceC2168608Uv
    public final void ub(MediumInfo info) throws JSONException {
        Intrinsics.checkNotNullParameter(info, "info");
        JSONObject jSONObject = new JSONObject();
        String id = info.getId();
        String str = "";
        if (id == null) {
            id = "";
        }
        jSONObject.put("id", id);
        String name = info.getName();
        if (name == null) {
            name = "";
        }
        jSONObject.put("keyword", name);
        int type = AnchorBusinessType.MEDIUM.getTYPE();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        String name2 = info.getName();
        if (name2 == null) {
            name2 = "";
        }
        EventBusWrapper.post(new C16YH(new AnchorTransData("user_click", type, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, name2, info.getTypeName(), 1, "", null, null)));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_post_page");
        String id2 = info.getId();
        if (id2 != null) {
            str = id2;
        }
        eventMapBuilderNewBuilder.appendParam("entertainment_id", str);
        eventMapBuilderNewBuilder.appendParam("type", "recom");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_entertainment_anchor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.miniapp.anchor.fragment.MediumElementsFragment", "com.ss.android.ugc.aweme.miniapp.anchor.fragment.MediumElementsFragment", "onAnchorAddClick", "(Lcom/ss/android/ugc/aweme/miniapp/anchor/response/model/MediumInfo;)V", "0");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }
}
