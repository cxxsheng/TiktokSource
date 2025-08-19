package com.ss.android.ugc.aweme.profile.subtab;

import X.C0XNL;
import X.C10OP;
import X.C10OX;
import X.C10XR;
import X.C1214150hak;
import X.C1668590tPi;
import X.C19269610Kd;
import X.C511380Jun;
import X.C818910Vxe;
import X.C853980XVh;
import X.InterfaceC19415310qq;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.commerce.base.view.OneShotPreDrawListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ProfileCollectLargeFontModeExp;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.subtab.FlexibleSpacingTabLayout;
import com.ss.android.ugc.aweme.profile.subtab.ProfileSubTabLayout;
import com.ss.android.ugc.aweme.profile.subtab.SubTabItemDataWrapper;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.AFLambdaS451S0000000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__IndentKt;

/* loaded from: classes33.dex */
public final class ProfileSubTabLayout extends FrameLayout {
    public C10OP<?> a;
    public int b;
    public Integer c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public Function2<? super TabLayout.Tab, ? super SubTabItemDataWrapper, Unit> h;
    public boolean i;
    public boolean j;
    public boolean k;
    public Function2<? super Integer, ? super Integer, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public TransmitHandler f11842m;
    public ViewPager n;
    public FlexibleSpacingTabLayout o;
    public C10XR p;

    public final int getDefaultLandingType() {
        return this.b;
    }

    public final C10OP<?> getMProfileSubTabManager() {
        return this.a;
    }

    public final boolean getNeedShowCount() {
        return this.d;
    }

    public final boolean getNeedShowLock() {
        return this.e;
    }

    public final Function2<Integer, Integer, Unit> getOnItemVisibleChange() {
        return this.l;
    }

    public final Function2<TabLayout.Tab, SubTabItemDataWrapper, Unit> getOnTabCreatedListener() {
        return this.h;
    }

    public final Integer getPageFrom() {
        return this.c;
    }

    public final boolean getShouldLandingForce() {
        return this.g;
    }

    public final boolean getShowIndicator() {
        return this.j;
    }

    public final int getCurSelectedPos() {
        FlexibleSpacingTabLayout flexibleSpacingTabLayout = this.o;
        if (flexibleSpacingTabLayout != null) {
            return flexibleSpacingTabLayout.getSelectedTabPosition();
        }
        return 0;
    }

    public final int getTabCount() {
        FlexibleSpacingTabLayout flexibleSpacingTabLayout = this.o;
        if (flexibleSpacingTabLayout != null) {
            return flexibleSpacingTabLayout.getTabCount();
        }
        return 0;
    }

    public final void setDefaultLandingType(int i) {
        this.b = i;
    }

    public final void setMProfileSubTabManager(C10OP<?> c10op) {
        this.a = c10op;
    }

    public final void setMyProfile(boolean z) {
        this.f = z;
    }

    public final void setNeedShowCount(boolean z) {
        this.d = z;
    }

    public final void setNeedShowLock(boolean z) {
        this.e = z;
    }

    public final void setPageFrom(Integer num) {
        this.c = num;
    }

    public final void setShouldLandingForce(boolean z) {
        this.g = z;
    }

    public final void setShowIndicator(boolean z) {
        this.j = z;
    }

    public final void setUpLandingType(int i) {
        this.b = i;
    }

    public final void setUsingInCollectionTab(boolean z) {
        this.i = z;
    }

    public final void setOnItemVisibleChange(Function2<? super Integer, ? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.l = function2;
    }

    public final void setOnTabCreatedListener(Function2<? super TabLayout.Tab, ? super SubTabItemDataWrapper, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.h = function2;
    }

    public final TabLayout.Tab LIZIZ(int i) {
        FlexibleSpacingTabLayout flexibleSpacingTabLayout;
        FlexibleSpacingTabLayout flexibleSpacingTabLayout2;
        boolean z = false;
        if (i >= 0 && (flexibleSpacingTabLayout2 = this.o) != null && i < flexibleSpacingTabLayout2.getTabCount()) {
            z = true;
        }
        if (!z || (flexibleSpacingTabLayout = this.o) == null) {
            return null;
        }
        return flexibleSpacingTabLayout.getTabAt(i);
    }

    public final void setupWithViewPager(ViewPager viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        this.n = viewPager;
        viewPager.addOnPageChangeListener(new TabLayout.TabLayoutOnPageChangeListener(this.o));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.sub2.ProfileSubTabLayout", "com_ss_android_ugc_aweme_profile_subtab_ProfileSubTabLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTabSelected(int i) {
        MutableLiveData<List<SubTabItemDataWrapper>> mutableLiveData;
        List<SubTabItemDataWrapper> value;
        FlexibleSpacingTabLayout flexibleSpacingTabLayout;
        TabLayout.Tab tabAt;
        C10OP<?> c10op = this.a;
        if (c10op != null && (mutableLiveData = c10op.LIZJ) != null && (value = mutableLiveData.getValue()) != null) {
            Iterator<SubTabItemDataWrapper> it = value.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                if (it.next().LIZ().LIZ == i) {
                    if (i2 >= 0 && (flexibleSpacingTabLayout = this.o) != null && (tabAt = flexibleSpacingTabLayout.getTabAt(i2)) != null) {
                        tabAt.select();
                        return;
                    }
                    return;
                }
                i2++;
            }
        }
    }

    public final void LIZLLL(TabLayout.Tab tab) {
        Object tag;
        DuxTextView duxTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (tab != null) {
            tag = tab.getTag();
        } else {
            tag = null;
        }
        if (tag instanceof Integer) {
            View customView = tab.getCustomView();
            if (customView != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.f1f);
            }
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof DuxTextView) && (duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
                duxTextView.setAlpha(1.0f);
                duxTextView.setTypeface(Typeface.defaultFromStyle(1));
            }
            C10OP<?> c10op = this.a;
            if (c10op != null) {
                Object tag2 = tab.getTag();
                Intrinsics.checkNotNull(tag2, "null cannot be cast to non-null type kotlin.Int");
                c10op.LJ(((Integer) tag2).intValue());
            }
        }
    }

    public final void setUpWithSubTabManager(C10OP<?> c10op) {
        if (c10op != null && (getContext() instanceof LifecycleOwner)) {
            this.a = c10op;
            MutableLiveData<List<SubTabItemDataWrapper>> mutableLiveData = c10op.LIZJ;
            if (mutableLiveData != null) {
                Object context = getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                mutableLiveData.observe((LifecycleOwner) context, new C511380Jun(new ALambdaS922S0100000_38(this, 717)));
            }
            FlexibleSpacingTabLayout flexibleSpacingTabLayout = this.o;
            if (flexibleSpacingTabLayout != null) {
                flexibleSpacingTabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: X.10OY
                    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                    public final void onTabReselected(TabLayout.Tab tab) {
                        this.a.LIZLLL(tab);
                    }

                    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                    public final void onTabSelected(TabLayout.Tab tab) {
                        DuxTextView duxTextView;
                        View customView;
                        this.a.LIZLLL(tab);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                        if (tab != null && (customView = tab.getCustomView()) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.f1f);
                        }
                        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof DuxTextView) && (duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
                            duxTextView.setAlpha(1.0f);
                            duxTextView.setTypeface(Typeface.defaultFromStyle(1));
                        }
                    }

                    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                    public final void onTabUnselected(TabLayout.Tab tab) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        Integer num;
                        DuxTextView duxTextView;
                        View customView;
                        Object tag = null;
                        if (tab != null && (customView = tab.getCustomView()) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.f1f);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                        }
                        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof DuxTextView) && (duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
                            duxTextView.setAlpha(0.6f);
                            duxTextView.setTypeface(Typeface.defaultFromStyle(0));
                        }
                        ProfileSubTabLayout profileSubTabLayout = this.a;
                        profileSubTabLayout.getClass();
                        if (tab != null) {
                            tag = tab.getTag();
                        }
                        if ((tag instanceof Integer) && (num = (Integer) tag) != null) {
                            int iIntValue = num.intValue();
                            C10OP<?> c10op2 = profileSubTabLayout.a;
                            if (c10op2 != null) {
                                c10op2.LIZLLL(iIntValue);
                            }
                        }
                    }
                });
            }
            FlexibleSpacingTabLayout flexibleSpacingTabLayout2 = this.o;
            if (flexibleSpacingTabLayout2 != null) {
                flexibleSpacingTabLayout2.setMScrollChangeListener(new InterfaceC19415310qq() { // from class: X.10OW
                    @Override // X.InterfaceC19415310qq
                    public final void LIZ() {
                    }

                    @Override // X.InterfaceC19415310qq
                    public final void LIZJ() {
                    }

                    @Override // X.InterfaceC19415310qq
                    public final void LIZIZ(int i, int i2) {
                        String string;
                        TabLayout.Tab tabAt;
                        View customView;
                        C10OP<?> mProfileSubTabManager;
                        MutableLiveData<List<SubTabItemDataWrapper>> mutableLiveData2;
                        List<SubTabItemDataWrapper> value;
                        SubTabItemDataWrapper subTabItemDataWrapper;
                        MutableLiveData<List<SubTabItemDataWrapper>> mutableLiveData3;
                        List<SubTabItemDataWrapper> value2;
                        StringBuilder sb = new StringBuilder("onVisiblePositionChange...firstVisiblePos = ");
                        sb.append(i);
                        sb.append(", lastVisiblePos = ");
                        sb.append(i2);
                        sb.append("\n                    |TabList = ");
                        C10OP<?> mProfileSubTabManager2 = this.LIZ.getMProfileSubTabManager();
                        if (mProfileSubTabManager2 != null && (mutableLiveData3 = mProfileSubTabManager2.LIZJ) != null && (value2 = mutableLiveData3.getValue()) != null) {
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value2, 10));
                            Iterator<T> it = value2.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((SubTabItemDataWrapper) it.next()).LIZJ);
                            }
                            string = arrayList.toString();
                        } else {
                            string = null;
                        }
                        sb.append(string);
                        sb.append("\n                ");
                        StringsKt__IndentKt.trimMargin$default(sb.toString(), null, 1, null);
                        this.LIZ.getOnItemVisibleChange().invoke(Integer.valueOf(i), Integer.valueOf(i2));
                        if (i > i2) {
                            return;
                        }
                        while (true) {
                            FlexibleSpacingTabLayout flexibleSpacingTabLayout3 = this.LIZ.o;
                            if (flexibleSpacingTabLayout3 != null && (tabAt = flexibleSpacingTabLayout3.getTabAt(i)) != null && (customView = tabAt.getCustomView()) != null && (mProfileSubTabManager = this.LIZ.getMProfileSubTabManager()) != null && (mutableLiveData2 = mProfileSubTabManager.LIZJ) != null && (value = mutableLiveData2.getValue()) != null && (subTabItemDataWrapper = value.get(i)) != null) {
                                this.LIZ.LIZ(customView, subTabItemDataWrapper);
                                if (i != i2) {
                                    i++;
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                    }

                    @Override // X.InterfaceC19415310qq
                    public final void LIZLLL(int i, FlexibleSpacingTabLayout.TabVisibility oldVisibility, FlexibleSpacingTabLayout.TabVisibility newVisibility, boolean z) {
                        C10OP<?> mProfileSubTabManager;
                        MutableLiveData<List<SubTabItemDataWrapper>> mutableLiveData2;
                        List<SubTabItemDataWrapper> value;
                        SubTabItemDataWrapper subTabItemDataWrapper;
                        int i2;
                        Intrinsics.checkNotNullParameter(oldVisibility, "oldVisibility");
                        Intrinsics.checkNotNullParameter(newVisibility, "newVisibility");
                        ProfileSubTabLayout profileSubTabLayout = this.LIZ;
                        if (profileSubTabLayout.i && (mProfileSubTabManager = profileSubTabLayout.getMProfileSubTabManager()) != null && (mutableLiveData2 = mProfileSubTabManager.LIZJ) != null && (value = mutableLiveData2.getValue()) != null && (subTabItemDataWrapper = (SubTabItemDataWrapper) CollectionsKt___CollectionsKt.getOrNull(value, i)) != null) {
                            FlexibleSpacingTabLayout.TabVisibility tabVisibility = FlexibleSpacingTabLayout.TabVisibility.VISIBLE_FULLY;
                            if (tabVisibility == newVisibility && this.LIZ.f) {
                                String strLIZ = C10OT.LIZ(subTabItemDataWrapper);
                                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                                eventMapBuilder.appendParam("enter_from", "personal_homepage");
                                eventMapBuilder.appendParam("tab_name", strLIZ);
                                eventMapBuilder.appendParam("rank", i);
                                eventMapBuilder.appendParam("is_ahead", subTabItemDataWrapper.LJ ? 1 : 0);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_collection_subtab_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.util.CollectMobUtil", "com.ss.android.ugc.aweme.profile.tab.util.CollectMobUtil", "mobTabShow", "(ZLcom/ss/android/ugc/aweme/profile/subtab/SubTabItemDataWrapper;I)V", "0");
                            }
                            if (z && this.LIZ.f) {
                                String strLIZ2 = C10OT.LIZ(subTabItemDataWrapper);
                                int i3 = 1;
                                if (newVisibility != FlexibleSpacingTabLayout.TabVisibility.INVISIBLE) {
                                    i2 = 1;
                                } else {
                                    i2 = 0;
                                }
                                if (newVisibility != tabVisibility) {
                                    i3 = 0;
                                }
                                EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
                                eventMapBuilder2.appendParam("enter_from", "personal_homepage");
                                eventMapBuilder2.appendParam("tab_name", strLIZ2);
                                eventMapBuilder2.appendParam("is_show", i2);
                                eventMapBuilder2.appendParam("is_total_show", i3);
                                eventMapBuilder2.appendParam("rank", i);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_collection_subtab_status", eventMapBuilder2.builder(), "com.ss.android.ugc.aweme.profile.tab.util.CollectMobUtil", "com.ss.android.ugc.aweme.profile.tab.util.CollectMobUtil", "mobTabStatus", "(ZLcom/ss/android/ugc/aweme/profile/subtab/SubTabItemDataWrapper;ILcom/ss/android/ugc/aweme/profile/subtab/FlexibleSpacingTabLayout$TabVisibility;)V", "0");
                            }
                        }
                    }
                });
            }
        }
    }

    /* JADX WARN: Type inference failed for: r9v2, types: [T, com.google.android.material.tabs.TabLayout$Tab, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final void LIZJ(final List<SubTabItemDataWrapper> list) {
        Object tag;
        boolean z;
        TabLayout.Tab tabAt;
        View customView;
        String strRelease;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        AppCompatTextView appCompatTextView;
        int i;
        boolean z2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        DuxTextView duxTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        int i2;
        DisplayMetrics displayMetrics;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        Integer cache;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        DuxBadgeView duxBadgeView;
        final FlexibleSpacingTabLayout flexibleSpacingTabLayout = this.o;
        if (flexibleSpacingTabLayout == null) {
            return;
        }
        TabLayout.Tab tabAt2 = flexibleSpacingTabLayout.getTabAt(flexibleSpacingTabLayout.getSelectedTabPosition());
        ViewGroup viewGroup = null;
        if (tabAt2 != null) {
            tag = tabAt2.getTag();
        } else {
            tag = null;
        }
        if (list == null || list.size() != flexibleSpacingTabLayout.getTabCount()) {
            flexibleSpacingTabLayout.removeAllTabs();
            if (list == null) {
                return;
            }
        }
        if (!list.isEmpty()) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final Ref.IntRef intRef = new Ref.IntRef();
            int size = list.size();
            int i3 = 0;
            while (i3 < size) {
                SubTabItemDataWrapper subTabItemDataWrapper = list.get(i3);
                TabLayout.Tab tabAt3 = flexibleSpacingTabLayout.getTabAt(i3);
                ?? r9 = tabAt3;
                if (tabAt3 == null) {
                    TabLayout.Tab tabNewTab = flexibleSpacingTabLayout.newTab();
                    View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2a3b, viewGroup);
                    AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nmu);
                    C853980XVh c853980XVh = C853980XVh.LIZ;
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    appCompatImageView.setImageDrawable(c853980XVh.LIZ(context));
                    if (ProfileCollectLargeFontModeExp.LIZ()) {
                        Intrinsics.checkNotNull(appCompatImageView);
                        ProfileLargeFontModeUtil.LIZ.getClass();
                        IndicatorExternalsKt.LIZ(appCompatImageView, ProfileLargeFontModeUtil.LJIIZILJ(12));
                        PandaViewUtils.LJIILIIL(appCompatImageView, ProfileLargeFontModeUtil.LJIIZILJ(12));
                    }
                    viewInflate.setBackground(null);
                    float f = 6;
                    float f2 = 5;
                    viewInflate.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    tabNewTab.setCustomView(viewInflate);
                    final TabLayout.TabView tabView = tabNewTab.view;
                    if (tabView != null) {
                        ViewCompat.setAccessibilityDelegate(tabView, new AccessibilityDelegateCompat() { // from class: X.05A1
                            @Override // androidx.core.view.AccessibilityDelegateCompat
                            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                                AppCompatTextView appCompatTextView2;
                                Intrinsics.checkNotNullParameter(host, "host");
                                Intrinsics.checkNotNullParameter(info, "info");
                                super.onInitializeAccessibilityNodeInfo(host, info);
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tabView, R.id.f1f);
                                CharSequence text = null;
                                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 instanceof DuxTextView) && (appCompatTextView2 = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6) != null) {
                                    text = appCompatTextView2.getText();
                                }
                                String strValueOf = String.valueOf(text);
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tabView, R.id.f1g);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.getVisibility() == 0) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(strValueOf);
                                    sb.append(", 有新消息");
                                    strValueOf = StringBuilderCache.release(sb);
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tabView, R.id.nmu);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.getVisibility() == 0) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(strValueOf);
                                    sb2.append(", 仅自己可见");
                                    strValueOf = StringBuilderCache.release(sb2);
                                }
                                info.setContentDescription(strValueOf);
                            }
                        });
                    }
                    flexibleSpacingTabLayout.addTab(tabNewTab, false);
                    r9 = tabNewTab;
                    if (list.size() - 1 == i3) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(flexibleSpacingTabLayout, 0);
                        r9 = tabNewTab;
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) {
                            ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                            r9 = tabNewTab;
                            if (viewGroup2 != null) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup2, i3);
                                r9 = tabNewTab;
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 != null) {
                                    C1214150hak.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, PandaViewUtils.LJIIL(12.0f));
                                    r9 = tabNewTab;
                                }
                            }
                        }
                    }
                }
                String str = subTabItemDataWrapper.LIZJ;
                if (str != null && str.length() != 0) {
                    strRelease = subTabItemDataWrapper.LIZJ;
                } else {
                    strRelease = subTabItemDataWrapper.LIZ().LIZIZ;
                }
                if (this.d && Intrinsics.compare(subTabItemDataWrapper.LIZLLL, 0L) != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append(' ');
                    sb.append(subTabItemDataWrapper.LIZLLL);
                    strRelease = StringBuilderCache.release(sb);
                }
                View customView2 = r9.getCustomView();
                if (customView2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView2, R.id.f1f);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof DuxTextView) {
                    appCompatTextView = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    if (appCompatTextView != null) {
                        appCompatTextView.setText(strRelease);
                        ProfileLargeFontModeUtil.LIZ.getClass();
                        appCompatTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(13));
                    }
                } else {
                    appCompatTextView = null;
                }
                if (this.j && appCompatTextView != null) {
                    i = 2;
                    appCompatTextView.setTextSize(2, 15.0f);
                } else {
                    i = 2;
                }
                this.h.invoke(r9, subTabItemDataWrapper);
                Integer num = this.c;
                if (num != null && num.intValue() == i) {
                    View customView3 = r9.getCustomView();
                    if (customView3 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView3, R.id.f1g);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = null;
                    }
                    if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 instanceof DuxBadgeView) && (duxBadgeView = (DuxBadgeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5) != null) {
                        duxBadgeView.hide();
                    }
                }
                if (subTabItemDataWrapper.LIZ().LIZ == 0 && Intrinsics.areEqual(subTabItemDataWrapper.LIZ().LIZIZ, "作品") && ((cache = C818910Vxe.LIZ.LJIILLIIL().getCache()) == null || cache.intValue() != 0)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (this.e && this.f) {
                    View customView4 = r9.getCustomView();
                    if (customView4 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView4, R.id.nmu);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
                    }
                    if (C19269610Kd.LIZIZ(subTabItemDataWrapper.LIZ().LIZ)) {
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
                        }
                    } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
                    }
                    Integer num2 = this.c;
                    if (num2 != null && num2.intValue() == 2) {
                        if (z2) {
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
                            }
                        } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
                        }
                    }
                }
                if (!this.j) {
                    View customView5 = r9.getCustomView();
                    if (customView5 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView5, R.id.f1f);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof DuxTextView) {
                        duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    } else {
                        duxTextView = null;
                    }
                    if (customView5 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView5, R.id.nmu);
                        customView5.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f08515c));
                        float f3 = 12;
                        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        float f4 = 5;
                        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getVisibility() == 0) {
                            f3 = 10;
                            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                        } else {
                            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                        }
                        i2 = 1;
                        customView5.setPadding(iRoundToInt, iRoundToInt2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, displayMetrics)), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
                        i2 = 1;
                    }
                    if (duxTextView != null) {
                        duxTextView.setAlpha(0.6f);
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                        LayoutParamExtensionsKt.LJI(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(i2, i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                    }
                }
                r9.setTag(Integer.valueOf(subTabItemDataWrapper.LIZ().LIZ));
                if (Intrinsics.areEqual(r9.getTag(), Integer.valueOf(this.b))) {
                    intRef.element = i3;
                }
                if (Intrinsics.areEqual(r9.getTag(), tag)) {
                    objectRef.element = r9;
                }
                i3++;
                viewGroup = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Tab Size: ");
            sb2.append(Integer.valueOf(flexibleSpacingTabLayout.getTabCount()));
            sb2.append(" refreshTabViews select:  tempCurTab == null ==> ");
            if (objectRef.element == 0) {
                z = true;
            } else {
                z = false;
            }
            sb2.append(z);
            sb2.append("  shouldLandingForce: ");
            sb2.append(this.g);
            StringBuilderCache.release(sb2);
            flexibleSpacingTabLayout.requestLayout();
            OneShotPreDrawListener.Companion.add(flexibleSpacingTabLayout, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.profile.subtab.ProfileSubTabLayout$refreshTabViews$$inlined$doOnPreDraw$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    TabLayout.Tab tabAt4;
                    TabLayout.Tab tabAt5;
                    View customView6;
                    if (objectRef.element != 0 && !this.getShouldLandingForce()) {
                        ((TabLayout.Tab) objectRef.element).select();
                    } else {
                        FlexibleSpacingTabLayout flexibleSpacingTabLayout2 = flexibleSpacingTabLayout;
                        if (flexibleSpacingTabLayout2 != null && (tabAt4 = flexibleSpacingTabLayout2.getTabAt(intRef.element)) != null) {
                            tabAt4.select();
                        }
                        this.getOnItemVisibleChange().invoke(Integer.valueOf(intRef.element), Integer.valueOf(intRef.element));
                    }
                    ProfileSubTabLayout profileSubTabLayout = this;
                    FlexibleSpacingTabLayout flexibleSpacingTabLayout3 = profileSubTabLayout.o;
                    if (flexibleSpacingTabLayout3 != null) {
                        int tabCount = flexibleSpacingTabLayout3.getTabCount();
                        int i4 = -1;
                        for (int i5 = 0; i5 < tabCount; i5++) {
                            FlexibleSpacingTabLayout flexibleSpacingTabLayout4 = profileSubTabLayout.o;
                            if (flexibleSpacingTabLayout4 != null && (tabAt5 = flexibleSpacingTabLayout4.getTabAt(i5)) != null && (customView6 = tabAt5.getCustomView()) != null) {
                                Rect rect = new Rect();
                                if (!customView6.getLocalVisibleRect(rect)) {
                                    continue;
                                } else {
                                    if (rect.right < customView6.getWidth()) {
                                        break;
                                    }
                                    i4 = i5;
                                }
                            }
                        }
                        if (i4 >= 0) {
                            profileSubTabLayout.l.invoke(0, Integer.valueOf(i4));
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
            if (this.i) {
                if (flexibleSpacingTabLayout.getNeedResetTabVisibility()) {
                    if (this.f11842m == null) {
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "ProfileSubTabLayout_refreshTabViews_mainHandler");
                        this.f11842m = transmitHandler;
                    }
                    TransmitHandler transmitHandler2 = this.f11842m;
                    if (transmitHandler2 != null) {
                        QmiHandler.removeMessages2(transmitHandler2, 0);
                    }
                    TransmitHandler transmitHandler3 = this.f11842m;
                    if (transmitHandler3 != null) {
                        transmitHandler3.postDelayed(new Runnable() { // from class: X.10Og
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                FlexibleSpacingTabLayout flexibleSpacingTabLayout2 = flexibleSpacingTabLayout;
                                if (flexibleSpacingTabLayout2 != null) {
                                    flexibleSpacingTabLayout2.LIZ();
                                }
                            }
                        }, 1000L);
                    }
                }
                int size2 = list.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    SubTabItemDataWrapper subTabItemDataWrapper2 = list.get(i4);
                    FlexibleSpacingTabLayout flexibleSpacingTabLayout2 = this.o;
                    if (flexibleSpacingTabLayout2 != null && (tabAt = flexibleSpacingTabLayout2.getTabAt(i4)) != null && (customView = tabAt.getCustomView()) != null && customView.getLocalVisibleRect(new Rect())) {
                        LIZ(customView, subTabItemDataWrapper2);
                    }
                }
                if (this.j) {
                    flexibleSpacingTabLayout.setSelectedTabIndicatorColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.Primary2));
                    flexibleSpacingTabLayout.setSelectedTabIndicatorHeight(DuxUnitExtensionKt.dp2px(2));
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileSubTabLayout(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = -1;
        this.d = true;
        this.e = true;
        this.h = AFLambdaS451S0000000_38.get$arr$(8);
        this.l = AFLambdaS417S0000000_4.get$arr$(104);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2be6, this, true);
        this.o = (FlexibleSpacingTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wn6);
    }

    public final void LIZ(View view, SubTabItemDataWrapper subTabItemDataWrapper) {
        IPoiService iPoiServiceLLJJJJLIIL;
        if (Intrinsics.areEqual(subTabItemDataWrapper.LIZJ, "团购")) {
            float width = (r0.right - r0.left) / view.getWidth();
            if (view.getLocalVisibleRect(new Rect()) && width >= 0.6666667f) {
                if (!this.k) {
                    C10OX.LIZLLL(this.f);
                    this.k = true;
                }
                if (subTabItemDataWrapper.LIZLLL > 0 && (iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL()) != null && iPoiServiceLLJJJJLIIL.LJJLIL() && this.p == null) {
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
                    int i = iArr[0];
                    Paint paint = new Paint();
                    paint.setTextSize(UIUtils.dip2Px(13.0f));
                    float fMeasureText = paint.measureText(ResUtilKt.getString(R.string.__res_0x7f116dc3));
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    float fDip2Px = fMeasureText + UIUtils.dip2Px(context, 12.0f);
                    float width2 = (fDip2Px - view.getWidth()) / 2;
                    Context context2 = getContext();
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                    C1668590tPi c1668590tPi = new C1668590tPi((Activity) context2);
                    c1668590tPi.LJIIIIZZ = true;
                    c1668590tPi.LJIILIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse);
                    c1668590tPi.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601d2);
                    String str = ResUtilKt.getString(R.string.__res_0x7f116dc3);
                    Intrinsics.checkNotNullParameter(str, "str");
                    c1668590tPi.LJIIJ = str;
                    c1668590tPi.LJII = 5000L;
                    c1668590tPi.LJIJJ = false;
                    c1668590tPi.LJIIZILJ = true;
                    c1668590tPi.LJJIFFI = UnitUtils.dp2px(8.0d);
                    c1668590tPi.LJ = false;
                    c1668590tPi.LJJI = true;
                    c1668590tPi.LJIJI = true;
                    this.p = new C10XR(c1668590tPi);
                    float f = i;
                    if (f >= width2 && i + view.getWidth() + width2 <= UIUtils.getScreenWidth(getContext())) {
                        C10XR c10xr = this.p;
                        if (c10xr != null) {
                            c10xr.LJIILIIL(view, 80, true);
                        }
                    } else if (f < width2) {
                        Context context3 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        float fDip2Px2 = UIUtils.dip2Px(context3, 8.0f);
                        C10XR c10xr2 = this.p;
                        if (c10xr2 != null) {
                            c10xr2.LJIIL(view, 80, fDip2Px2, -((int) fDip2Px2));
                        }
                    } else {
                        Context context4 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        float fDip2Px3 = (fDip2Px + UIUtils.dip2Px(context4, 16.0f)) - view.getWidth();
                        C10XR c10xr3 = this.p;
                        if (c10xr3 != null) {
                            c10xr3.LJIIL(view, 80, fDip2Px3, -((int) fDip2Px3));
                        }
                    }
                    IPoiService iPoiServiceLLJJJJLIIL2 = PoiServiceImpl.LLJJJJLIIL();
                    if (iPoiServiceLLJJJJLIIL2 != null) {
                        iPoiServiceLLJJJJLIIL2.LJJIL();
                    }
                }
            }
        }
    }
}
