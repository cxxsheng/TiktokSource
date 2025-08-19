package com.ss.android.ugc.aweme.profile.tab.ui;

import X.AbstractC19287710Rc;
import X.C10O4;
import X.C10O9;
import X.C10OE;
import X.C10OH;
import X.C10OU;
import X.C10P5;
import X.C10XR;
import X.C1326640kWB;
import X.C19269510Kc;
import X.C19269610Kd;
import X.C19269810Kf;
import X.C19282510Pc;
import X.C2235411CUm;
import X.InterfaceC1214170ham;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.collection.CollectCategoryViewModel;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotBusiness;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CollectTabClassificationFragment extends AbstractC19287710Rc implements IProfileTabVisibleListener, DmtTabLayout.OnTabSelectedListener, C10OU {
    public C19282510Pc A;
    public DmtStatusView l;

    /* renamed from: m, reason: collision with root package name */
    public C10OE f11853m;
    public DmtTabLayout n;
    public ViewPager o;
    public C10XR p;
    public String r;
    public String s;
    public Bundle u;
    public boolean v;
    public boolean x;
    public final Bundle q = new Bundle();

    /* renamed from: t, reason: collision with root package name */
    public String f11854t = "";
    public final Map<String, Boolean> w = new LinkedHashMap();
    public boolean y = true;
    public final Lazy z = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 599));
    public final Lazy B = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 598));

    @Override // X.C10OU
    public final void C9() {
    }

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
    }

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        return false;
    }

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/tab/ui/CollectTabClassificationFragment";
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CollectTabClassificationFragment";
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        return false;
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        View view = getView();
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sr_);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ProfileDotManager profileDotManager = ProfileDotManager.a;
        C10OH c10oh = (C10OH) this.B.getValue();
        profileDotManager.getClass();
        ProfileDotManager.LLIIIZ("collect_tab_node", c10oh);
    }

    public final void IV() {
        DmtStatusView dmtStatusView = this.l;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
        CollectCategoryViewModel collectCategoryViewModel = (CollectCategoryViewModel) this.z.getValue();
        if (collectCategoryViewModel != null) {
            String str = this.r;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = this.s;
            if (str3 != null) {
                str2 = str3;
            }
            C10O9 c10o9 = new C10O9();
            c10o9.LIZ = new ALambdaS922S0100000_38(this, 721);
            c10o9.LIZIZ = new ALambdaS922S0100000_38(this, 722);
            collectCategoryViewModel.Zk1(this, str, str2, c10o9);
        }
    }

    public final boolean HV(int i) {
        View viewLJIIL;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DmtTabLayout dmtTabLayout = this.n;
        if (dmtTabLayout != null) {
            viewLJIIL = dmtTabLayout.LJIIL(i);
        } else {
            viewLJIIL = null;
        }
        if (viewLJIIL == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIL, R.id.red_dot)) == null || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
    public final void onTabReselected(DmtTabLayout.Tab tab) throws Resources.NotFoundException {
        ActivityResultCaller activityResultCaller;
        if (tab == null) {
            return;
        }
        ViewPager viewPager = this.o;
        if (viewPager != null) {
            viewPager.setCurrentItem(tab.getPosition());
        }
        if (this.y) {
            this.y = false;
            C10OE c10oe = this.f11853m;
            if (c10oe != null) {
                activityResultCaller = (Fragment) CollectionsKt___CollectionsKt.getOrNull(c10oe.c, tab.getPosition());
            } else {
                activityResultCaller = null;
            }
            if (activityResultCaller instanceof IProfileTabVisibleListener) {
                ((IProfileTabVisibleListener) activityResultCaller).V0(true, IProfileTabVisibleListener.VisibleChangeType.PARENT_SWITCH_CHANGE);
            }
        }
    }

    @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
    public final void onTabUnselected(DmtTabLayout.Tab tab) {
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (tab == null) {
            return;
        }
        C2235411CUm c2235411CUm = tab.LJII;
        ActivityResultCaller activityResultCaller = null;
        if (c2235411CUm != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2235411CUm, android.R.id.text1);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2235411CUm, R.id.nn__res_0x7f0a5bb8);
        } else {
            textView = null;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        Context context = getContext();
        if (context != null && textView != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        C10OE c10oe = this.f11853m;
        if (c10oe != null) {
            activityResultCaller = (Fragment) CollectionsKt___CollectionsKt.getOrNull(c10oe.c, tab.getPosition());
        }
        if (activityResultCaller instanceof IProfileTabVisibleListener) {
            ((IProfileTabVisibleListener) activityResultCaller).V0(false, IProfileTabVisibleListener.VisibleChangeType.PARENT_SWITCH_CHANGE);
        }
    }

    @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
    public final void onTabSelected(DmtTabLayout.Tab tab) throws Resources.NotFoundException {
        C10O4 c10o4;
        TextView textView;
        ImageView imageView;
        ArrayList arrayList;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        List<C19269810Kf> listLIZJ;
        List<C10O4> list;
        if (tab == null) {
            return;
        }
        ViewPager viewPager = this.o;
        if (viewPager != null) {
            viewPager.setCurrentItem(tab.getPosition());
        }
        String.valueOf(tab.LIZJ);
        C10OE c10oe = this.f11853m;
        if (c10oe != null && (list = c10oe.a) != null) {
            c10o4 = list.get(tab.getPosition());
        } else {
            c10o4 = null;
        }
        C2235411CUm c2235411CUm = tab.LJII;
        if (c2235411CUm != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2235411CUm, android.R.id.text1);
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2235411CUm, R.id.nn__res_0x7f0a5bb8);
        } else {
            textView = null;
            imageView = null;
        }
        Context context = getContext();
        if (context != null) {
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
            }
            if (c10o4 != null && (listLIZJ = c10o4.LIZJ()) != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ, 10));
                Iterator<T> it = listLIZJ.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C19269810Kf) it.next()).LIZLLL());
                }
            } else {
                arrayList = null;
            }
            if (c10o4 == null || c10o4.LIZ() != 8 ? !(!C19269610Kd.LIZLLL(arrayList) || (C19269510Kc.LJIIIZ() && C1326640kWB.LIZIZ() == 0)) : !(!C19269610Kd.LIZLLL(arrayList) || C19269510Kc.LJIIIZ() || C1326640kWB.LIZIZ() != 0)) {
                if (imageView != null) {
                    imageView.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060187), PorterDuff.Mode.SRC_IN);
                    ViewExtensionsKt.LJIIIIZZ(imageView);
                }
            }
            if (c2235411CUm != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2235411CUm, R.id.red_dot)) != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
        }
        ProfileDotManager.a.LIZLLL(null, "collect_tab_classification_tab_node", true);
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener
    public final void V0(boolean z, IProfileTabVisibleListener.VisibleChangeType changeType) {
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        IV();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.l = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.getBoolean("use_pager_style");
        }
        this.n = (DmtTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wn6);
        this.o = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uwb);
        DmtTabLayout dmtTabLayout = this.n;
        if (dmtTabLayout != null) {
            dmtTabLayout.setCustomTabViewResId(R.layout.__res_0x7f0d2b05);
        }
        ProfileDotManager.a.LJJIJIIJIL("collect_tab_classification_tab_node", ProfileDotBusiness.COLLECT_TAB, (C10OH) this.B.getValue());
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ViewPager viewPager = this.o;
            if (viewPager != null) {
                viewPager.setOffscreenPageLimit(3);
            }
            ViewPager viewPager2 = this.o;
            if (viewPager2 != null) {
                viewPager2.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.10OF
                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrollStateChanged(int i) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrolled(int i, float f, int i2) {
                    }

                    /* JADX WARN: Removed duplicated region for block: B:47:0x00b6 A[PHI: r5
                      0x00b6: PHI (r5v1 int) = (r5v0 int), (r5v0 int), (r5v0 int), (r5v4 int) binds: [B:37:0x0098, B:39:0x009c, B:41:0x00a4, B:46:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onPageSelected(int r13) {
                        /*
                            Method dump skipped, instructions count: 273
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C10OF.onPageSelected(int):void");
                    }
                });
            }
            DmtTabLayout dmtTabLayout2 = this.n;
            if (dmtTabLayout2 != null) {
                dmtTabLayout2.setTabMode(0);
            }
            DmtTabLayout dmtTabLayout3 = this.n;
            if (dmtTabLayout3 != null) {
                dmtTabLayout3.setAutoFillWhenScrollable(true);
            }
            DmtTabLayout dmtTabLayout4 = this.n;
            if (dmtTabLayout4 != null) {
                dmtTabLayout4.setSelectedTabIndicatorColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.Primary2));
            }
            DmtTabLayout dmtTabLayout5 = this.n;
            if (dmtTabLayout5 != null) {
                dmtTabLayout5.setSelectedTabIndicatorHeight(PandaViewUtils.LJIIL(2.0f));
            }
            DmtTabLayout dmtTabLayout6 = this.n;
            if (dmtTabLayout6 != null) {
                dmtTabLayout6.addOnTabSelectedListener(this);
            }
            DmtTabLayout dmtTabLayout7 = this.n;
            if (dmtTabLayout7 != null) {
                dmtTabLayout7.setTabMargin(0);
            }
            DmtTabLayout dmtTabLayout8 = this.n;
            if (dmtTabLayout8 != null) {
                dmtTabLayout8.setTabPaddingStart(0);
            }
            DmtTabLayout dmtTabLayout9 = this.n;
            if (dmtTabLayout9 != null) {
                dmtTabLayout9.setTabPaddingEnd(0);
            }
            DmtTabLayout dmtTabLayout10 = this.n;
            if (dmtTabLayout10 != null && (viewTreeObserver = dmtTabLayout10.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(viewTreeObserver, new ViewTreeObserver.OnScrollChangedListener() { // from class: X.10OG
                    /* JADX WARN: Removed duplicated region for block: B:93:0x01d8  */
                    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onScrollChanged() {
                        /*
                            Method dump skipped, instructions count: 482
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C10OG.onScrollChanged():void");
                    }
                });
            }
            DmtTabLayout dmtTabLayout11 = this.n;
            if (dmtTabLayout11 != null) {
                dmtTabLayout11.setOnTabClickListener(new InterfaceC1214170ham() { // from class: X.10OB
                    @Override // X.InterfaceC1214170ham
                    public final void LIZ(DmtTabLayout.Tab tab) {
                        this.a.x = true;
                        tab.LIZIZ();
                        this.a.x = false;
                    }
                });
            }
        }
        Context context = getContext();
        if (context != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
            Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
            DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(context, R.style.__res_0x7f120720));
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextSecondary));
            dmtTextView.setText(R.string.__res_0x7f115413);
            builderCreateDefaultBuilder.setErrorView(dmtTextView);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 3514));
            DmtStatusView dmtStatusView = this.l;
            if (dmtStatusView != null) {
                dmtStatusView.reset();
            }
            DmtStatusView dmtStatusView2 = this.l;
            if (dmtStatusView2 != null) {
                dmtStatusView2.setBuilder(builderCreateDefaultBuilder);
            }
        }
        V0(true, IProfileTabVisibleListener.VisibleChangeType.PARENT_PAGE_CHANGE);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2aa1, viewGroup, false);
    }

    @Override // X.AbstractC19287710Rc
    public final void vV(C10P5 data, boolean z, int i) {
        String uid;
        Intrinsics.checkNotNullParameter(data, "data");
        super.vV(data, z, i);
        User user = data.LIZIZ;
        String secUid = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        this.r = uid;
        Bundle bundle = this.q;
        String str = "";
        if (uid == null) {
            uid = "";
        }
        bundle.putString("uid", uid);
        User user2 = data.LIZIZ;
        if (user2 != null) {
            secUid = user2.getSecUid();
        }
        this.s = secUid;
        Bundle bundle2 = this.q;
        if (secUid != null) {
            str = secUid;
        }
        bundle2.putString("sec_user_id", str);
        this.f11854t = data.LJIIL;
        this.u = data.LJI;
    }
}
