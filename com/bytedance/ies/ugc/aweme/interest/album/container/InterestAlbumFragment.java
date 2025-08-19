package com.bytedance.ies.ugc.aweme.interest.album.container;

import X.C12ZW;
import X.C1360905Ee;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS26S0200000_13;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel;
import com.bytedance.ies.ugc.aweme.interest.api.ActivityAnchorInfo;
import com.bytedance.ies.ugc.aweme.interest.api.GetAlbumMediaListResponse;
import com.bytedance.ies.ugc.aweme.interest.api.PrivilegeInfo;
import com.bytedance.ies.ugc.aweme.interest.base.InterestBaseFragment;
import com.bytedance.ies.ugc.aweme.interest.ui.CustomNoTintDrawable;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes6.dex */
public final class InterestAlbumFragment extends InterestBaseFragment {
    public final Lazy g = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(InterestAlbumViewModel.class), new ALambdaS838S0100000_7((Fragment) this, 1046), null);
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 52));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 49));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 51));

    @Override // com.bytedance.ies.ugc.aweme.interest.base.InterestBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/interest/album/container/InterestAlbumFragment";
    }

    @Override // com.bytedance.ies.ugc.aweme.interest.base.InterestBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "InterestAlbumFragment";
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class InterestTab {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ InterestTab[] $VALUES;
        public static final InterestTab AWEME;
        public static final InterestTab GALLERY;
        public final String mobName;
        public final String title;

        public static EnumEntries<InterestTab> getEntries() {
            return $ENTRIES;
        }

        public final String getMobName() {
            return this.mobName;
        }

        public final String getTitle() {
            return this.title;
        }

        public static InterestTab[] values() {
            return (InterestTab[]) $VALUES.clone();
        }

        static {
            InterestTab interestTab = new InterestTab("GALLERY", 0, "相册", "album");
            GALLERY = interestTab;
            InterestTab interestTab2 = new InterestTab("AWEME", 1, "作品", "post");
            AWEME = interestTab2;
            InterestTab[] interestTabArr = {interestTab, interestTab2};
            $VALUES = interestTabArr;
            $ENTRIES = EnumEntriesKt.enumEntries(interestTabArr);
        }

        public static InterestTab valueOf(String str) {
            return (InterestTab) Enum.valueOf(InterestTab.class, str);
        }

        public InterestTab(String str, int i, String str2, String str3) {
            this.title = str2;
            this.mobName = str3;
        }
    }

    public final InterestAlbumViewModel xV() {
        return (InterestAlbumViewModel) this.g.getValue();
    }

    public final ViewPager getViewPager() {
        View view = getView();
        if (view != null) {
            return (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l5l);
        }
        return null;
    }

    public final DmtTextView vV() {
        View view = getView();
        if (view != null) {
            return (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l42);
        }
        return null;
    }

    public final DmtTextView wV() {
        View view = getView();
        if (view != null) {
            return (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l44);
        }
        return null;
    }

    public final String uV() {
        ActivityAnchorInfo activityAnchor;
        String anchorName;
        GetAlbumMediaListResponse value = xV().d.getValue();
        if (value == null || (activityAnchor = value.getActivityAnchor()) == null || (anchorName = activityAnchor.getAnchorName()) == null) {
            return (String) this.e.getValue();
        }
        return anchorName;
    }

    public final void BV() {
        PrivilegeInfo privilege;
        GetAlbumMediaListResponse value = xV().d.getValue();
        if (value != null && (privilege = value.getPrivilege()) != null) {
            if (xV().g.getValue().booleanValue()) {
                DmtTextView dmtTextViewVV = vV();
                if (dmtTextViewVV != null) {
                    ViewExtentionKt.LIZIZ(dmtTextViewVV, CommonUtilsKt.LJIILL(privilege.getCanDownload()));
                }
                DmtTextView dmtTextViewWV = wV();
                if (dmtTextViewWV != null) {
                    ViewExtensionsKt.makeGone(dmtTextViewWV);
                    return;
                }
                return;
            }
            DmtTextView dmtTextViewVV2 = vV();
            if (dmtTextViewVV2 != null) {
                ViewExtensionsKt.makeGone(dmtTextViewVV2);
            }
            DmtTextView dmtTextViewWV2 = wV();
            if (dmtTextViewWV2 == null) {
                return;
            }
            ViewExtentionKt.LIZIZ(dmtTextViewWV2, CommonUtilsKt.LJIILL(privilege.getCanUpload()));
        }
    }

    public final void zV(int i) {
        if (((Pair) ((List) this.h.getValue()).get(i)).getFirst() == InterestTab.GALLERY) {
            BV();
        } else {
            DmtTextView dmtTextViewWV = wV();
            if (dmtTextViewWV != null) {
                ViewExtensionsKt.makeGone(dmtTextViewWV);
            }
            DmtTextView dmtTextViewVV = vV();
            if (dmtTextViewVV != null) {
                ViewExtensionsKt.makeGone(dmtTextViewVV);
            }
        }
        if (xV().d.getValue() != null) {
            String tabName = ((InterestTab) ((Pair) ((List) this.h.getValue()).get(i)).getFirst()).getMobName();
            Intrinsics.checkNotNullParameter(tabName, "tabName");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_activity_aibum_tab_change", (Map<String, String>) MapsKt__MapsKt.plus(C1360905Ee.LIZ, TuplesKt.to("to_tab_name", tabName)), "com.bytedance.ies.ugc.aweme.interest.mob.InterestMobUtils", "com.bytedance.ies.ugc.aweme.interest.mob.InterestMobUtils", "mobAlbumSwitchTab", "(Ljava/lang/String;)V", "0");
        }
    }

    public final void AV(String str, Function0<Unit> function0) {
        DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(fragmentActivityRequireActivity, new NoticeBiz() { // from class: X.19DW
        });
        builder.setLeftTitle(str);
        builder.setLeftIconAttrs(AFLambdaS367S0000000_13.get$arr$(34));
        builder.setRightTitle("发布到抖音");
        builder.setRightTextAttrs(AFLambdaS356S0000000_4.get$arr$(144));
        builder.setRightIconAttrs(AFLambdaS354S0000000_2.get$arr$(91));
        builder.setPopViewClickAction(new ALambdaS897S0100000_13(function0, (Function0<Unit>) 54));
        builder.build().show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0149  */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object CV(java.util.List<com.ss.android.ugc.aweme.services.composer.flow.result.AlbumFlowItem> r11, kotlin.coroutines.Continuation<? super java.lang.Boolean> r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.interest.album.container.InterestAlbumFragment.CV(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DmtTextView dmtTextView;
        DmtTextView dmtTextView2;
        TabLayout tabLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        TextView textView;
        Intrinsics.checkNotNullParameter(view, "view");
        if (getActivityId().length() != 0) {
            this.e.getValue().getClass();
        }
        View view2 = getView();
        if (view2 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.l5j)) != null) {
            textView.setText((String) this.e.getValue());
        }
        View view3 = getView();
        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.l5i)) != null) {
            ViewExtentionKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, StringExtKt.isNotNullOrEmpty(getActivityId()));
        }
        ViewPager viewPager = getViewPager();
        if (viewPager != null) {
            ViewExtensionsKt.LJIIIIZZ(viewPager);
            viewPager.setAdapter((PagerAdapter) this.k.getValue());
            viewPager.setNestedScrollingEnabled(true);
        }
        View view4 = getView();
        if (view4 != null && (tabLayout = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.l5d)) != null) {
            ViewExtensionsKt.LJIIIIZZ(tabLayout);
            tabLayout.setupWithViewPager(getViewPager());
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            Drawable drawableLIZJ = C12ZW.LIZJ(contextRequireContext, R.drawable.__res_0x7f084114);
            if (drawableLIZJ != null) {
                tabLayout.setSelectedTabIndicator(new CustomNoTintDrawable(drawableLIZJ));
            }
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new InterestAlbumFragment$initView$3(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new InterestAlbumFragment$initView$4(this, null), 3, null);
        View view5 = getView();
        if (view5 != null && (dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.l5h)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS16S0200000_2(dmtTextView2, this, 221));
        }
        View view6 = getView();
        if (view6 != null && (dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.l5i)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS16S0200000_2(dmtTextView, this, 222));
        }
        DmtTextView dmtTextViewWV = wV();
        if (dmtTextViewWV != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewWV, new ACListenerS16S0200000_2(dmtTextViewWV, this, 223));
        }
        View view7 = getView();
        if (view7 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.l43)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS26S0200000_13(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 3));
        }
        DmtTextView dmtTextViewVV = vV();
        if (dmtTextViewVV != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewVV, new ACListenerS26S0200000_13(dmtTextViewVV, this, 4));
        }
        ViewPager viewPager2 = getViewPager();
        if (viewPager2 != null) {
            viewPager2.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0Lzu
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    this.a.zV(i);
                }
            });
        }
        zV(0);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3530, viewGroup, false);
    }
}
