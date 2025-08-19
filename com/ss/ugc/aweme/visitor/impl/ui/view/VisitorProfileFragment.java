package com.ss.ugc.aweme.visitor.impl.ui.view;

import X.AnonymousClass0253;
import X.C05MD;
import X.C0M4E;
import X.C1175290ga4;
import X.C1190920gzH;
import X.C1190940gzJ;
import X.C290600BKl;
import X.C817760Vvn;
import Y.ACListenerS40S0100000_2;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.uikit.viewpager.FragmentPagerAdapter;
import com.bytedance.lighten.loader.SmartImageView;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.visitor.impl.ui.view.VisitorProfileFragment;
import com.ss.ugc.aweme.visitor.impl.ui.view.aweme.list.VisitorProfileAwemeListFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes20.dex */
public final class VisitorProfileFragment extends AmeBaseFragment {
    public DuxTextView f;
    public DuxTabLayout g;
    public ViewPager h;
    public AppBarLayout j;
    public SmartImageView k;
    public DuxImageView l;

    /* renamed from: m, reason: collision with root package name */
    public DuxImageView f14179m;
    public View n;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 506));
    public AppBarLayoutState d = AppBarLayoutState.EXPANDED;
    public final int e = UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
    public final C1175290ga4 o = new AppBarLayout.OnOffsetChangedListener() { // from class: X.0ga4
        @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
            if (i == 0) {
                VisitorProfileFragment visitorProfileFragment = this.a;
                VisitorProfileFragment.AppBarLayoutState appBarLayoutState = visitorProfileFragment.d;
                VisitorProfileFragment.AppBarLayoutState appBarLayoutState2 = VisitorProfileFragment.AppBarLayoutState.EXPANDED;
                if (appBarLayoutState != appBarLayoutState2) {
                    visitorProfileFragment.d = appBarLayoutState2;
                    View view = visitorProfileFragment.n;
                    if (view != null) {
                        view.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            }
            if (Math.abs(i) >= appBarLayout.getTotalScrollRange()) {
                VisitorProfileFragment visitorProfileFragment2 = this.a;
                VisitorProfileFragment.AppBarLayoutState appBarLayoutState3 = visitorProfileFragment2.d;
                VisitorProfileFragment.AppBarLayoutState appBarLayoutState4 = VisitorProfileFragment.AppBarLayoutState.COLLAPSED;
                if (appBarLayoutState3 == appBarLayoutState4) {
                    return;
                }
                visitorProfileFragment2.d = appBarLayoutState4;
                View view2 = visitorProfileFragment2.n;
                if (view2 == null) {
                    return;
                }
                view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(visitorProfileFragment2.getResources(), R.color.BGPrimary));
                return;
            }
            VisitorProfileFragment visitorProfileFragment3 = this.a;
            VisitorProfileFragment.AppBarLayoutState appBarLayoutState5 = visitorProfileFragment3.d;
            VisitorProfileFragment.AppBarLayoutState appBarLayoutState6 = VisitorProfileFragment.AppBarLayoutState.INTERMEDIATE;
            if (appBarLayoutState5 == appBarLayoutState6) {
                return;
            }
            visitorProfileFragment3.d = appBarLayoutState6;
            View view3 = visitorProfileFragment3.n;
            if (view3 == null) {
                return;
            }
            view3.setBackgroundColor(0);
        }
    };

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/ugc/aweme/visitor/impl/ui/view/VisitorProfileFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VisitorProfileFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AppBarLayoutState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AppBarLayoutState[] $VALUES;
        public static final AppBarLayoutState COLLAPSED;
        public static final AppBarLayoutState EXPANDED;
        public static final AppBarLayoutState INTERMEDIATE;

        public static EnumEntries<AppBarLayoutState> getEntries() {
            return $ENTRIES;
        }

        public static AppBarLayoutState[] values() {
            return (AppBarLayoutState[]) $VALUES.clone();
        }

        static {
            AppBarLayoutState appBarLayoutState = new AppBarLayoutState("EXPANDED", 0);
            EXPANDED = appBarLayoutState;
            AppBarLayoutState appBarLayoutState2 = new AppBarLayoutState("COLLAPSED", 1);
            COLLAPSED = appBarLayoutState2;
            AppBarLayoutState appBarLayoutState3 = new AppBarLayoutState("INTERMEDIATE", 2);
            INTERMEDIATE = appBarLayoutState3;
            AppBarLayoutState[] appBarLayoutStateArr = {appBarLayoutState, appBarLayoutState2, appBarLayoutState3};
            $VALUES = appBarLayoutStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(appBarLayoutStateArr);
        }

        public static AppBarLayoutState valueOf(String str) {
            return (AppBarLayoutState) Enum.valueOf(AppBarLayoutState.class, str);
        }

        public AppBarLayoutState(String str, int i) {
        }
    }

    public final AnonymousClass0253 vV() {
        return (AnonymousClass0253) this.c.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void uV() {
        /*
            r7 = this;
            boolean r2 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.isNightMode()
            r5 = 0
            if (r2 == 0) goto L96
            kotlin.Lazy r0 = com.ss.ugc.aweme.visitor.impl.settings.VisitorProfileDefaultCoverSetting.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0gzK r0 = (X.C1190950gzK) r0
            if (r0 == 0) goto L25
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.LIZIZ()
            if (r0 == 0) goto L25
            java.util.List r0 = r0.getUrlList()
            if (r0 == 0) goto L25
            java.lang.Object r0 = r0.get(r5)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L27
        L25:
            java.lang.String r0 = "https://p3-ky-teen.byteimg.com/tos-cn-i-k2zgvza1kd/guest_profile_default_dark_cover.png~tplv-k2zgvza1kd-image.image"
        L27:
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r0)
            com.bytedance.lighten.loader.SmartImageView r0 = r7.k
            r1.into(r0)
            r1.display()
            r3 = 0
            if (r2 == 0) goto L85
            kotlin.Lazy r0 = com.ss.ugc.aweme.visitor.impl.settings.VisitorProfileDefaultCoverSetting.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0gzK r0 = (X.C1190950gzK) r0
            if (r0 == 0) goto L94
            java.lang.String r2 = r0.LIZ()
        L44:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "#00"
            r1.append(r0)
            r6 = 1
            if (r2 == 0) goto L59
            java.lang.String r3 = r2.substring(r6)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
        L59:
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            int r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r2)
            int r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            android.graphics.drawable.GradientDrawable r2 = new android.graphics.drawable.GradientDrawable
            android.graphics.drawable.GradientDrawable$Orientation r1 = android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM
            r0 = 2
            int[] r0 = new int[r0]
            r0[r5] = r3
            r0[r6] = r4
            r2.<init>(r1, r0)
            com.bytedance.dux.image.DuxImageView r0 = r7.l
            if (r0 == 0) goto L7d
            r0.setBackground(r2)
        L7d:
            com.bytedance.dux.image.DuxImageView r0 = r7.f14179m
            if (r0 == 0) goto L84
            r0.setBackgroundColor(r4)
        L84:
            return
        L85:
            kotlin.Lazy r0 = com.ss.ugc.aweme.visitor.impl.settings.VisitorProfileDefaultCoverSetting.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0gzK r0 = (X.C1190950gzK) r0
            if (r0 == 0) goto L94
            java.lang.String r2 = r0.LIZJ()
            goto L44
        L94:
            r2 = r3
            goto L44
        L96:
            kotlin.Lazy r0 = com.ss.ugc.aweme.visitor.impl.settings.VisitorProfileDefaultCoverSetting.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0gzK r0 = (X.C1190950gzK) r0
            if (r0 == 0) goto Lb4
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.LIZLLL()
            if (r0 == 0) goto Lb4
            java.util.List r0 = r0.getUrlList()
            if (r0 == 0) goto Lb4
            java.lang.Object r0 = r0.get(r5)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L27
        Lb4:
            java.lang.String r0 = "https://p3-ky-teen.byteimg.com/tos-cn-i-k2zgvza1kd/guest_profile_default_light_cover.png~tplv-k2zgvza1kd-image.image"
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.aweme.visitor.impl.ui.view.VisitorProfileFragment.uV():void");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void refreshUserInfoEvent(C290600BKl event) {
        Intrinsics.checkNotNullParameter(event, "event");
        vV().Yk1();
        uV();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void scrollAwemeListToTopEvent(C0M4E event) {
        Intrinsics.checkNotNullParameter(event, "event");
        AppBarLayout appBarLayout = this.j;
        if (appBarLayout != null) {
            appBarLayout.setExpanded(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    @org.greenrobot.eventbus.Subscribe(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onVisitorEvent(X.C1328290kYq r5) {
        /*
            r4 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = r5.LIZIZ()
            if (r0 == 0) goto L3c
            X.0253 r0 = r4.vV()
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.profile.model.User> r0 = r0.c
            java.lang.Object r3 = r0.getValue()
            com.ss.android.ugc.aweme.profile.model.User r3 = (com.ss.android.ugc.aweme.profile.model.User) r3
            int r2 = r5.LIZ
            r0 = 3
            r1 = 0
            if (r2 == r0) goto L4e
            r0 = 4
            if (r2 == r0) goto L3d
            if (r3 == 0) goto L33
            int r0 = r3.getFollowingCount()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L2a:
            if (r0 == 0) goto L30
            int r1 = r0.intValue()
        L30:
            r3.setFollowingCount(r1)
        L33:
            X.0253 r0 = r4.vV()
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.profile.model.User> r0 = r0.c
            r0.setValue(r3)
        L3c:
            return
        L3d:
            if (r3 == 0) goto L33
            int r0 = r3.getFollowingCount()
            int r0 = r0 + (-1)
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L2a
        L4e:
            if (r3 == 0) goto L33
            int r0 = r3.getFollowingCount()
            int r0 = r0 + 1
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.aweme.visitor.impl.ui.view.VisitorProfileFragment.onVisitorEvent(X.0kYq):void");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws IllegalAccessException, Resources.NotFoundException, InstantiationException {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        SmartImageView smartImageView;
        DuxImageView duxImageView;
        DuxImageView duxImageView2;
        DuxTextView duxTextView;
        DuxTabLayout duxTabLayout;
        ViewPager viewPager;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        ViewGroup.LayoutParams layoutParams;
        float f;
        float f2;
        ViewGroup.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(view, "view");
        EventBusWrapper.register(this);
        View view2 = getView();
        AppBarLayout appBarLayout = null;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._4v__res_0x7f0ac82a);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
            layoutParams2.height = UIUtils.getStatusBarHeight(getContext());
        }
        View view3 = getView();
        if (view3 != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._4v2_res_0x7f0ac821);
        } else {
            smartImageView = null;
        }
        this.k = smartImageView;
        View view4 = getView();
        if (view4 != null) {
            duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._4v1_res_0x7f0ac820);
        } else {
            duxImageView = null;
        }
        this.l = duxImageView;
        View view5 = getView();
        if (view5 != null) {
            duxImageView2 = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._4v3_res_0x7f0ac822);
        } else {
            duxImageView2 = null;
        }
        this.f14179m = duxImageView2;
        SmartImageView smartImageView2 = this.k;
        if (smartImageView2 != null && (layoutParams = smartImageView2.getLayoutParams()) != null) {
            if (PadCommonServiceImpl.LIZJ().isPad()) {
                f = this.e;
                f2 = 0.4090909f;
            } else {
                f = this.e;
                f2 = 0.5625f;
            }
            layoutParams.height = (int) (f * f2);
        }
        uV();
        View view6 = getView();
        if (view6 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._4v4_res_0x7f0ac823)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS40S0100000_2(this, 4501));
        }
        View view7 = getView();
        if (view7 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id._4v8_res_0x7f0ac827)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(this, 4502));
        }
        View view8 = getView();
        if (view8 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id._4v6_res_0x7f0ac825)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 4503));
        }
        View view9 = getView();
        if (view9 != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id._4v7_res_0x7f0ac826);
        } else {
            duxTextView = null;
        }
        this.f = duxTextView;
        vV().c.observe(getViewLifecycleOwner(), new C05MD(new ALambdaS910S0100000_26(this, 691)));
        View view10 = getView();
        if (view10 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id._4v__res_0x7f0ac82c);
        }
        View view11 = getView();
        if (view11 != null) {
            duxTabLayout = (DuxTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id._4v__res_0x7f0ac82b);
        } else {
            duxTabLayout = null;
        }
        this.g = duxTabLayout;
        if (duxTabLayout != null) {
            duxTabLayout.setMinimumHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + UIUtils.getStatusBarHeight(getContext()));
        }
        View view12 = getView();
        if (view12 != null) {
            viewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view12, R.id.bie);
        } else {
            viewPager = null;
        }
        this.h = viewPager;
        View view13 = getView();
        if (view13 != null) {
            appBarLayout = (AppBarLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view13, R.id._4vy_res_0x7f0ac81d);
        }
        this.j = appBarLayout;
        if (appBarLayout != null) {
            appBarLayout.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) this.o);
        }
        AnonymousClass0253 anonymousClass0253VV = vV();
        ((ArrayList) anonymousClass0253VV.a).clear();
        ArrayList arrayList = new ArrayList();
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f1170bd);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        arrayList.add(new C1190920gzH(VisitorProfileAwemeListFragment.class, strLJFF));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1190920gzH c1190920gzH = (C1190920gzH) it.next();
            VisitorProfileAwemeListFragment visitorProfileAwemeListFragmentNewInstance = c1190920gzH.LIZ.newInstance();
            List<C1190940gzJ> list = anonymousClass0253VV.a;
            Intrinsics.checkNotNull(visitorProfileAwemeListFragmentNewInstance);
            ((ArrayList) list).add(new C1190940gzJ(visitorProfileAwemeListFragmentNewInstance, c1190920gzH));
        }
        final FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        final List<C1190940gzJ> list2 = vV().a;
        FragmentPagerAdapter fragmentPagerAdapter = new FragmentPagerAdapter(childFragmentManager, list2) { // from class: X.0gzI
            public final List<C1190940gzJ> a;

            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                return this.a.size();
            }

            @Override // com.bytedance.ies.uikit.viewpager.FragmentPagerAdapter
            public final Fragment getItem(int i) {
                return this.a.get(i).LIZ;
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final CharSequence getPageTitle(int i) {
                return this.a.get(i).LIZIZ.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(childFragmentManager);
                Intrinsics.checkNotNullParameter(childFragmentManager, "fm");
                Intrinsics.checkNotNullParameter(list2, "fragmentModeList");
                this.a = list2;
            }
        };
        ViewPager viewPager2 = this.h;
        if (viewPager2 != null) {
            viewPager2.setAdapter(fragmentPagerAdapter);
        }
        DuxTabLayout duxTabLayout2 = this.g;
        if (duxTabLayout2 != null) {
            duxTabLayout2.setCustomTabViewResId(R.layout.__res_0x7f0d44de);
            duxTabLayout2.setupWithViewPager(this.h);
            duxTabLayout2.setTabMode(0);
        }
        vV().Yk1();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d44d6, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
