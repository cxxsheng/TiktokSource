package com.ss.android.ugc.aweme.profile.ui.core;

import X.C03XM;
import X.C1303810jvM;
import X.C1328330kYu;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TabHost;
import android.widget.TabWidget;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.tabhost.FragmentTabHost;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.core.MyPandaContainerFragment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MyPandaContainerFragment extends AmeBaseFragment {
    public static final Class<MyPandaFragment> j = MyPandaFragment.class;
    public static final Class<?> k = C1328330kYu.LIZIZ.LJIIIIZZ();
    public FragmentTabHost c;
    public String d;
    public boolean e;
    public boolean f;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 599));
    public final C1303810jvM h = new C03XM() { // from class: X.0jvM
        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogin(User user) {
            String secUid;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUserLogin:$");
            if (user != null) {
                secUid = user.getSecUid();
            } else {
                secUid = null;
            }
            sb.append(secUid);
            ALog.i("MyPandaContainerFragment-LOG", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("login changed, changeTab now(isVisibleToUser):");
            sb2.append(this.a.e);
            ALog.i("MyPandaContainerFragment-LOG", StringBuilderCache.release(sb2));
            MyPandaContainerFragment myPandaContainerFragment = this.a;
            if (myPandaContainerFragment.e) {
                AbstractC21633419ej abstractC21633419ej = (AbstractC21633419ej) myPandaContainerFragment.g.getValue();
                if (abstractC21633419ej != null) {
                    abstractC21633419ej.Ol1("MyPandaContainerFragment#tryChangeTabOnLogin", true);
                }
                this.a.vV();
                return;
            }
            myPandaContainerFragment.f = true;
        }
    };

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/ui/core/MyPandaContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MyPandaContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ALog.d("MyPandaContainerFragment-LOG", "onDestroyView");
        AccountProxyService.userService().removeUserChangeListener(this.h);
    }

    public final void vV() {
        if (AccountProxyService.userService().isLogin()) {
            wV(true);
        } else {
            wV(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        Fragment currentFragment;
        super.onHiddenChanged(z);
        FragmentTabHost fragmentTabHost = this.c;
        if (fragmentTabHost != null && (currentFragment = fragmentTabHost.getCurrentFragment()) != null) {
            currentFragment.onHiddenChanged(z);
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        Fragment currentFragment;
        super.setUserVisibleHint(z);
        this.e = z;
        FragmentTabHost fragmentTabHost = this.c;
        if (fragmentTabHost != null && (currentFragment = fragmentTabHost.getCurrentFragment()) != null) {
            currentFragment.setUserVisibleHint(z);
        }
        if (this.f && this.e) {
            ALog.i("MyPandaContainerFragment-LOG", "notifyChangeStyleWhenVisible");
            this.f = false;
            vV();
        }
    }

    public final void wV(boolean z) {
        String str;
        Fragment currentFragment;
        Fragment currentFragment2;
        if (z) {
            str = "tag_style_login";
        } else {
            str = "tag_style_visitor";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doChangeTabStyle, lastTag:");
        sb.append(this.d);
        sb.append(", toTag:");
        sb.append(str);
        ALog.i("MyPandaContainerFragment-LOG", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(str, this.d)) {
            return;
        }
        FragmentTabHost fragmentTabHost = this.c;
        if (fragmentTabHost != null && (currentFragment2 = fragmentTabHost.getCurrentFragment()) != null) {
            currentFragment2.setUserVisibleHint(false);
        }
        FragmentTabHost fragmentTabHost2 = this.c;
        if (fragmentTabHost2 != null) {
            fragmentTabHost2.setCurrentTabByTag(str);
        }
        this.d = str;
        FragmentTabHost fragmentTabHost3 = this.c;
        if (fragmentTabHost3 != null && (currentFragment = fragmentTabHost3.getCurrentFragment()) != null) {
            currentFragment.setUserVisibleHint(true);
        }
        if (Intrinsics.areEqual(this.d, "tag_style_visitor") && Intrinsics.areEqual(str, "tag_style_login")) {
            Class<?> cls = k;
            try {
                FragmentTabHost fragmentTabHost4 = this.c;
                if (fragmentTabHost4 != null) {
                    fragmentTabHost4.removeFragment(cls);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.co.myp1", "rem", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("MyPandaContainerFragment-LOG", "remove:" + e);
                EnsureManager.ensureNotReachHere(e);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        TabWidget tabWidget;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ALog.d("MyPandaContainerFragment-LOG", "onViewCreated");
        Context activity = getActivity();
        if (activity == null) {
            activity = ActivityStack.getMainActivity();
            if (!(activity instanceof FragmentActivity)) {
                activity = null;
            }
        }
        FragmentTabHost fragmentTabHost = this.c;
        if (fragmentTabHost != null) {
            fragmentTabHost.setup(activity, getChildFragmentManager(), R.id.ztr);
        }
        FragmentTabHost fragmentTabHost2 = this.c;
        if (fragmentTabHost2 != null && (tabWidget = fragmentTabHost2.getTabWidget()) != null) {
            tabWidget.setVisibility(8);
        }
        FragmentTabHost fragmentTabHost3 = this.c;
        if (fragmentTabHost3 != null) {
            uV(fragmentTabHost3, k, "tag_style_visitor", getArguments());
        }
        FragmentTabHost fragmentTabHost4 = this.c;
        if (fragmentTabHost4 != null) {
            uV(fragmentTabHost4, j, "tag_style_login", getArguments());
        }
        vV();
        AccountProxyService.userService().addUserChangeListener(this.h);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ALog.d("MyPandaContainerFragment-LOG", "onCreateView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ab5, viewGroup, false);
        FragmentTabHost fragmentTabHost = (FragmentTabHost) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rxh);
        this.c = fragmentTabHost;
        if (fragmentTabHost != null) {
            fragmentTabHost.setHideWhenTabChanged(true);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static void uV(FragmentTabHost fragmentTabHost, Class cls, String str, Bundle bundle) {
        TabHost.TabSpec tabSpecNewTabSpec = fragmentTabHost.newTabSpec(str);
        Intrinsics.checkNotNullExpressionValue(tabSpecNewTabSpec, "newTabSpec(...)");
        tabSpecNewTabSpec.setIndicator(str);
        try {
            fragmentTabHost.addTab(tabSpecNewTabSpec, cls, bundle);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.co.myp1", "afrcla", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("MyPandaContainerFragment-LOG", "add:" + e);
            EnsureManager.ensureNotReachHere(e);
        }
    }
}
