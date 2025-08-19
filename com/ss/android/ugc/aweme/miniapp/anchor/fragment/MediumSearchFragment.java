package com.ss.android.ugc.aweme.miniapp.anchor.fragment;

import X.C1339250kqW;
import X.C16YH;
import X.InterfaceC2168608Uv;
import android.os.Bundle;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.miniapp.anchor.adapter.MediumSearchAdapter;
import com.ss.android.ugc.aweme.miniapp.anchor.adapter.OnItemClickListener;
import com.ss.android.ugc.aweme.miniapp.anchor.model.MediumSearchModel;
import com.ss.android.ugc.aweme.miniapp.anchor.response.model.MediumInfo;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class MediumSearchFragment extends SearchElementsFragment<MediumInfo, MediumSearchAdapter.MediumSearchViewHolder> implements OnItemClickListener<MediumInfo>, InterfaceC2168608Uv {
    @Override // com.ss.android.ugc.aweme.miniapp.anchor.fragment.SearchElementsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/miniapp/anchor/fragment/MediumSearchFragment";
    }

    @Override // com.ss.android.ugc.aweme.miniapp.anchor.fragment.SearchElementsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MediumSearchFragment";
    }

    @Override // com.ss.android.ugc.aweme.miniapp.anchor.fragment.SearchElementsFragment
    public final void initView() {
        super.initView();
        EditText editText = this.e;
        if (editText != null) {
            editText.setHint("搜索影视综艺");
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.anchor.fragment.SearchElementsFragment
    public final void uV() {
        MediumSearchAdapter mediumSearchAdapter = new MediumSearchAdapter();
        this.g = mediumSearchAdapter;
        mediumSearchAdapter.b = this;
        Intrinsics.checkNotNull(mediumSearchAdapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.miniapp.anchor.adapter.MediumSearchAdapter");
        mediumSearchAdapter.c = this;
        super.uV();
    }

    @Override // com.ss.android.ugc.aweme.miniapp.anchor.fragment.SearchElementsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.c = "medium_search_history";
        this.q = new MediumSearchModel();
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
        eventMapBuilderNewBuilder.appendParam("type", "search");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_entertainment_anchor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.miniapp.anchor.fragment.MediumSearchFragment", "com.ss.android.ugc.aweme.miniapp.anchor.fragment.MediumSearchFragment", "onAnchorAddClick", "(Lcom/ss/android/ugc/aweme/miniapp/anchor/response/model/MediumInfo;)V", "0");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.anchor.fragment.SearchElementsFragment, X.C0XH9
    public final void onRefreshResult(List<MediumInfo> list, boolean z) {
        super.onRefreshResult(list, z);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_post_page");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_entertainment_anchor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.miniapp.anchor.fragment.MediumSearchFragment", "com.ss.android.ugc.aweme.miniapp.anchor.fragment.MediumSearchFragment", "onRefreshResult", "(Ljava/util/List;Z)V", "0");
    }
}
