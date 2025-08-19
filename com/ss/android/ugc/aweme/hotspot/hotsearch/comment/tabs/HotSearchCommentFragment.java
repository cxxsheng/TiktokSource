package com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs;

import X.C859370Xgi;
import X.C859720XhH;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.GrayFrameLayout;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.intent.HotSearchCommentParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes14.dex */
public final class HotSearchCommentFragment extends AmeBaseFragment {
    public View c;
    public GrayFrameLayout d;
    public DmtTabLayout e;
    public ViewPager f;
    public View g;
    public boolean h;
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 469));

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/hotspot/hotsearch/comment/tabs/HotSearchCommentFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "HotSearchCommentFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
        super.onDestroy();
    }

    public final C859370Xgi uV() {
        return (C859370Xgi) this.j.getValue();
    }

    @Subscribe
    public final void onStatusViewShowEvent(C859720XhH event) {
        Integer numValueOf;
        GrayFrameLayout grayFrameLayout;
        Intrinsics.checkNotNullParameter(event, "event");
        Integer num = event.LIZ;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            numValueOf = Integer.valueOf(activity.hashCode());
        } else {
            numValueOf = null;
        }
        if (!Intrinsics.areEqual(num, numValueOf)) {
            return;
        }
        if (event.LIZIZ) {
            if (!event.LIZJ && (grayFrameLayout = this.d) != null) {
                grayFrameLayout.setVisibility(8);
                return;
            }
            return;
        }
        GrayFrameLayout grayFrameLayout2 = this.d;
        if (grayFrameLayout2 == null) {
            return;
        }
        grayFrameLayout2.setVisibility(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0141  */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r7, android.os.Bundle r8) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSearchCommentFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        EventBusWrapper.register(this);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1615, viewGroup, false);
    }

    public final void vV(String str, String str2, String str3) {
        String previousPage;
        String hotspotParam;
        HotSearchCommentParam hotSearchCommentParam;
        HotSearchCommentParam hotSearchCommentParam2;
        HotSearchCommentParam hotSearchCommentParam3;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "hotspot_discussion");
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        eventMapBuilderNewBuilder.appendParam("from_tab_name", str2);
        eventMapBuilderNewBuilder.appendParam("to_tab_name", str3);
        C859370Xgi c859370XgiUV = uV();
        String searchParam = null;
        if (c859370XgiUV != null && (hotSearchCommentParam3 = c859370XgiUV.c) != null) {
            previousPage = hotSearchCommentParam3.getPreviousPage();
        } else {
            previousPage = null;
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
        C859370Xgi c859370XgiUV2 = uV();
        if (c859370XgiUV2 != null && (hotSearchCommentParam2 = c859370XgiUV2.c) != null) {
            hotspotParam = hotSearchCommentParam2.getHotspotParam();
        } else {
            hotspotParam = null;
        }
        eventMapBuilderNewBuilder.appendParam("hotspot_params", hotspotParam);
        C859370Xgi c859370XgiUV3 = uV();
        if (c859370XgiUV3 != null && (hotSearchCommentParam = c859370XgiUV3.c) != null) {
            searchParam = hotSearchCommentParam.getSearchParam();
        }
        eventMapBuilderNewBuilder.appendParam("search_params", searchParam);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_discussion_tab_change", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSearchCommentFragment", "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSearchCommentFragment", "sendTabChangeEventNew", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
