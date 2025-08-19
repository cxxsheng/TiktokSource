package com.ss.android.ugc.aweme.following.group;

import X.C19460310y6;
import X.InterfaceC1214170ham;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class FollowingGroupTabFragment extends AmeBaseFragment implements ViewPager.OnPageChangeListener {
    public String g;
    public Map<Integer, View> c = new LinkedHashMap();
    public final List<Fragment> d = new ArrayList();
    public final List<String> e = new ArrayList();
    public final List<String> f = new ArrayList();
    public final Lazy h = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS851S0100000_20(this, 413));

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/following/group/FollowingGroupTabFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FollowingGroupTabFragment";
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        String string2 = null;
        if (arguments != null) {
            string = arguments.getString("first_enter_group_type");
        } else {
            string = null;
        }
        this.g = string;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.back_btn), new ACListenerS40S0100000_2(this, 2219));
        ((TextView) _$_findCachedViewById(R.id.vz6)).setText(getString(R.string.__res_0x7f116eed));
        FollowingCustomGroupFragment followingCustomGroupFragment = new FollowingCustomGroupFragment();
        String string3 = getString(R.string.__res_0x7f116eea);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        uV(followingCustomGroupFragment, "CUSTOM_GROUP_FRAGMENT", string3);
        FollowingBaseGroupFragment followingBaseGroupFragment = new FollowingBaseGroupFragment() { // from class: X.0XKu
            public Map<Integer, View> g = new LinkedHashMap();

            @Override // com.ss.android.ugc.aweme.following.group.FollowingBaseGroupFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneFullName() {
                return "com/ss/android/ugc/aweme/following/group/FollowingSystemGroupFragment";
            }

            @Override // com.ss.android.ugc.aweme.following.group.FollowingBaseGroupFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneSimpleName() {
                return "FollowingSystemGroupFragment";
            }

            @Override // com.ss.android.ugc.aweme.following.group.FollowingBaseGroupFragment
            public final String uV() {
                return "system";
            }

            @Override // com.ss.android.ugc.aweme.following.group.FollowingBaseGroupFragment
            public final void _$_clearFindViewByIdCache() {
                this.g.clear();
            }

            @Override // com.ss.android.ugc.aweme.following.group.FollowingBaseGroupFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
            public final void onDestroyView() {
                super.onDestroyView();
                _$_clearFindViewByIdCache();
            }

            @Override // com.ss.android.ugc.aweme.following.group.FollowingBaseGroupFragment
            public final void initData() {
                wV().Zk1(0, 1);
            }

            @Override // com.ss.android.ugc.aweme.following.group.FollowingBaseGroupFragment
            public final void onLoadMore() {
                wV().Yk1(0);
            }

            @Override // com.ss.android.ugc.aweme.following.group.FollowingBaseGroupFragment
            public final View getEmptyView() {
                Context context = getContext();
                Intrinsics.checkNotNull(context);
                DuxVacantView duxVacantView = new DuxVacantView(context, null, null, 14);
                duxVacantView.setPadding(0, 0, 0, DuxUnitExtensionKt.dp2px(80));
                duxVacantView.getStatusImageView().setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                duxVacantView.setStatusImage(ResUtilKt.getDrawable(R.drawable.__res_0x7f083487));
                duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.SMALL);
                duxVacantView.disableAutoFitImageSize();
                duxVacantView.getTitleView().setTextSize(0, DuxUnitExtensionKt.dp2px(17.0f));
                String string4 = getString(R.string.__res_0x7f116f08);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                duxVacantView.setTitle(string4);
                ViewExtensionsKt.makeGone(duxVacantView.getDescView());
                ViewExtensionsKt.makeGone(duxVacantView.getBtnView());
                ViewExtensionsKt.makeGone(duxVacantView.getSolutionEntranceView());
                return duxVacantView;
            }

            @Override // com.ss.android.ugc.aweme.following.group.FollowingBaseGroupFragment
            public final View _$_findCachedViewById(int i) {
                if (this.g == null) {
                    this.g = new LinkedHashMap();
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.g.get(Integer.valueOf(i));
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                    View view2 = getView();
                    if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, i)) != null) {
                        this.g.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    } else {
                        return null;
                    }
                }
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }

            @Override // com.ss.android.ugc.aweme.following.group.FollowingBaseGroupFragment
            public final void xV(boolean z) {
                if (z) {
                    ((DmtStatusView) _$_findCachedViewById(R.id.uje)).showEmpty();
                    _$_findCachedViewById(R.id.pf9).setVisibility(8);
                    _$_findCachedViewById(R.id.j_e).setVisibility(8);
                } else {
                    ((DmtStatusView) _$_findCachedViewById(R.id.uje)).reset();
                    _$_findCachedViewById(R.id.j_e).setVisibility(0);
                }
            }
        };
        String string4 = getString(R.string.__res_0x7f116f11);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        uV(followingBaseGroupFragment, "SYSTEM_GROUP_FRAGMENT", string4);
        Map<Integer, String> map = C19460310y6.LIZ;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("enter_from");
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", string2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("all_follow_group_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "logAllFollowGroupShow", "(Ljava/lang/String;)V", "0");
        ViewPager viewPager = (ViewPager) _$_findCachedViewById(R.id.viewpager);
        viewPager.addOnPageChangeListener(this);
        viewPager.setCurrentItem(CollectionsKt___CollectionsKt.indexOf((List<? extends String>) this.e, this.g));
        viewPager.setAdapter((PagerAdapter) this.h.getValue());
        DmtTabLayout dmtTabLayout = (DmtTabLayout) _$_findCachedViewById(R.id.wn6);
        if (dmtTabLayout != null) {
            dmtTabLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTabLayout.getResources(), R.color.BGPrimary));
            dmtTabLayout.setCustomTabViewResId(R.layout.__res_0x7f0d2b35);
            dmtTabLayout.setAutoFillWhenScrollable(true);
            int iDp2px = UnitUtils.dp2px(16.0d);
            dmtTabLayout.LJIJJ(iDp2px, iDp2px);
            dmtTabLayout.setupWithViewPager((ViewPager) _$_findCachedViewById(R.id.viewpager));
            dmtTabLayout.setOnTabClickListener(new InterfaceC1214170ham() { // from class: X.0XhI
                @Override // X.InterfaceC1214170ham
                public final void LIZ(DmtTabLayout.Tab tab) {
                    if (tab != null) {
                        tab.LIZ = "from_click";
                    }
                    tab.LIZIZ();
                }
            });
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2aac, viewGroup, false);
    }

    public final void uV(FollowingBaseGroupFragment followingBaseGroupFragment, String str, String str2) {
        FragmentManager childFragmentManager = getChildFragmentManager();
        int size = ((ArrayList) this.d).size();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("android:switcher:");
        sb.append(R.id.viewpager);
        sb.append(':');
        sb.append(size);
        Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(StringBuilderCache.release(sb));
        Fragment fragment = followingBaseGroupFragment;
        if (fragmentFindFragmentByTag != null) {
            fragment = fragmentFindFragmentByTag;
        }
        fragment.setArguments(getArguments());
        ((ArrayList) this.d).add(fragment);
        ((ArrayList) this.e).add(str);
        ((ArrayList) this.f).add(str2);
    }
}
