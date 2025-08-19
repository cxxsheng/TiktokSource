package com.ss.android.ugc.aweme.discover.ui.intermediate;

import X.C1163880gHf;
import X.C1168240gOh;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.btm.api.BtmSDK;
import com.ss.android.ugc.aweme.discover.settings.IntermediateSettingsHistory;
import com.ss.android.ugc.aweme.discover.settings.PoiLifeMallIntermediateContainerSettingsHistory;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class ContainerIntermediatePoiLifeMallFragment extends ContainerIntermediateFragment {
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 197));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 198));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9543m = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 199));

    @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment
    public final String CV() {
        return "poiLifeMall";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/intermediate/ContainerIntermediatePoiLifeMallFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ContainerIntermediatePoiLifeMallFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment
    public final IntermediateSettingsHistory zV() {
        return PoiLifeMallIntermediateContainerSettingsHistory.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment
    public final Integer AV() {
        IntermediateSettingsHistory intermediateSettingsHistory = PoiLifeMallIntermediateContainerSettingsHistory.LIZJ;
        if (intermediateSettingsHistory != null) {
            return intermediateSettingsHistory.LIZIZ();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment
    public final void EV() {
        BtmSDK.INSTANCE.registerPageInstance(this, "a1128.b7968", true);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
    @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.ugc.android.cachalot.core.model.FeedModel BV(com.ss.android.ugc.aweme.search.model.SearchEnterParam r5) {
        /*
            r4 = this;
            r3 = 0
            if (r5 == 0) goto L4f
            java.lang.String r1 = r5.getEnterSearchFrom()
        L7:
            java.lang.String r0 = "life_mall_channel"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L1d
            if (r5 == 0) goto L4d
            java.lang.String r1 = r5.getEnterSearchFrom()
        L15:
            java.lang.String r0 = "life_mall_channel_search"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L3c
        L1d:
            boolean r0 = X.C013I.LIZ
            if (r0 != 0) goto L3c
            com.bytedance.ies.abmock.SettingsManager r2 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            java.lang.Class<com.ss.ugc.android.cachalot.core.model.FeedModel> r1 = com.ss.ugc.android.cachalot.core.model.FeedModel.class
            java.lang.String r0 = "dynamic_config_search_transfer_life"
            java.lang.Object r0 = r2.getValueSafely(r0, r1, r3)
            com.ss.ugc.android.cachalot.core.model.FeedModel r0 = (com.ss.ugc.android.cachalot.core.model.FeedModel) r0
            if (r0 != 0) goto L3b
            android.content.Context r1 = r4.getContext()
            java.lang.String r0 = "intermediate/search_poi_life_mall_fallback.json"
            com.ss.ugc.android.cachalot.core.model.FeedModel r0 = r4.wV(r1, r0)
        L3b:
            return r0
        L3c:
            com.ss.ugc.android.cachalot.core.model.FeedModel r0 = X.C1163890gHg.LIZ()
            if (r0 != 0) goto L3b
            android.content.Context r1 = r4.getContext()
            java.lang.String r0 = "intermediate/search_life_transfer_fallback.json"
            com.ss.ugc.android.cachalot.core.model.FeedModel r0 = r4.wV(r1, r0)
            return r0
        L4d:
            r1 = r3
            goto L15
        L4f:
            r1 = r3
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediatePoiLifeMallFragment.BV(com.ss.android.ugc.aweme.search.model.SearchEnterParam):com.ss.ugc.android.cachalot.core.model.FeedModel");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(C1168240gOh event) throws JSONException {
        String str;
        String strOptString;
        Intrinsics.checkNotNullParameter(event, "event");
        if (((Boolean) this.f9543m.getValue()).booleanValue()) {
            if (Intrinsics.areEqual(event.LIZIZ, "history")) {
                str = "search_history";
            } else if (Intrinsics.areEqual(event.LIZIZ, "suggest")) {
                str = "recom_search";
            } else {
                str = event.LIZJ;
            }
            JSONObject jSONObject = event.LJFF;
            if (jSONObject != null) {
                strOptString = jSONObject.optString("recommend_word_session_id");
            } else {
                strOptString = null;
            }
            C1163880gHf.LIZIZ(event.LIZ.getWord(), str, event.LIZ.getId(), strOptString);
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            C1163880gHf.LIZ(fragmentActivityRequireActivity);
            return;
        }
        super.onMessageEvent(event);
    }
}
