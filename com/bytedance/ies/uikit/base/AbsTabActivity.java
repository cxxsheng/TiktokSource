package com.bytedance.ies.uikit.base;

import X.C1261510ip8;
import X.C1261570ipE;
import android.R;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TabHost;
import android.widget.TabWidget;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.tabhost.FragmentTabHost;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes22.dex */
public abstract class AbsTabActivity extends AbsActivity {
    public LayoutInflater mInflater;
    public String mPendingTag;
    public FragmentTabHost mTabHost;
    public TabWidget mTabWidget;
    public Map<String, WeakReference<View>> mIndicatorMap = new HashMap();
    public final FragmentTabHost.OnTabSwitchListener mTabListener = new FragmentTabHost.OnTabSwitchListener() { // from class: com.bytedance.ies.uikit.base.AbsTabActivity.1
        @Override // com.bytedance.ies.uikit.tabhost.FragmentTabHost.OnTabSwitchListener
        public void onTabSwitched(String str, Fragment fragment, Fragment fragment2) {
            AbsTabActivity.this.handleTabSwitch(str, fragment, fragment2);
        }
    };

    public boolean com_bytedance_ies_uikit_base_AbsTabActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_bytedance_ies_uikit_base_AbsTabActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_bytedance_ies_uikit_base_AbsTabActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_bytedance_ies_uikit_base_AbsTabActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_bytedance_ies_uikit_base_AbsTabActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_bytedance_ies_uikit_base_AbsTabActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_bytedance_ies_uikit_base_AbsTabActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_bytedance_ies_uikit_base_AbsTabActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public String getCurrentTabTag() {
        return this.mTabHost.getCurrentTabTag();
    }

    public Fragment getCurrentFragment() {
        FragmentTabHost fragmentTabHost = this.mTabHost;
        if (fragmentTabHost != null) {
            return fragmentTabHost.getCurrentFragment();
        }
        return null;
    }

    public static void com_bytedance_ies_uikit_base_AbsTabActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(AbsTabActivity absTabActivity) {
        com_bytedance_ies_uikit_base_AbsTabActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(absTabActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(absTabActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.uik.ba.AbsTabActivity", "com_bytedance_ies_uikit_base_AbsTabActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_bytedance_ies_uikit_base_AbsTabActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(AbsTabActivity absTabActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(absTabActivity);
        absTabActivity.com_bytedance_ies_uikit_base_AbsTabActivity__onResume$___twin___();
    }

    public static void com_bytedance_ies_uikit_base_AbsTabActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(AbsTabActivity absTabActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(absTabActivity);
        absTabActivity.com_bytedance_ies_uikit_base_AbsTabActivity__onStart$___twin___();
    }

    public View getIndicatorView(String str) {
        WeakReference<View> weakReference = this.mIndicatorMap.get(str);
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public static void com_bytedance_ies_uikit_base_AbsTabActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(AbsTabActivity absTabActivity) {
        absTabActivity.com_bytedance_ies_uikit_base_AbsTabActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(absTabActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.uik.ba.AbsTabActivity", "com_bytedance_ies_uikit_base_AbsTabActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void initTab(Bundle bundle, List<TabEntry> list) throws Throwable {
        this.mInflater = LayoutInflater.from(this);
        FragmentTabHost fragmentTabHost = (FragmentTabHost) findViewById(R.id.tabhost);
        this.mTabHost = fragmentTabHost;
        fragmentTabHost.setHideWhenTabChanged(true);
        this.mTabHost.setOnTabSwitchListener(this.mTabListener);
        this.mTabHost.setup(this, getSupportFragmentManager(), com.ss.android.ugc.aweme.R.id.vhr);
        this.mTabWidget = (TabWidget) findViewById(R.id.tabs);
        for (TabEntry tabEntry : list) {
            TabHost.TabSpec tabSpecNewTabSpec = this.mTabHost.newTabSpec(tabEntry.tag);
            View viewMakeIndicator = makeIndicator(tabEntry.tag, tabEntry.title, tabEntry.icon);
            tabSpecNewTabSpec.setIndicator(viewMakeIndicator);
            this.mTabHost.addTab(tabSpecNewTabSpec, tabEntry.clz, tabEntry.args);
            this.mIndicatorMap.put(tabEntry.tag, new WeakReference<>(viewMakeIndicator));
        }
        this.mPendingTag = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void handleTabSwitch(String str, Fragment fragment, Fragment fragment2) {
        if (fragment2 != 0 && (fragment2 instanceof ITabFragment)) {
            ((ITabFragment) fragment2).onTabUnSelected();
        }
        if (fragment != 0 && (fragment instanceof ITabFragment)) {
            ((ITabFragment) fragment).onTabSelected();
        }
    }

    public static boolean com_bytedance_ies_uikit_base_AbsTabActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(AbsTabActivity absTabActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), absTabActivity.getClass().getName(), null);
        }
        return absTabActivity.com_bytedance_ies_uikit_base_AbsTabActivity__onKeyDown$___twin___(i, keyEvent);
    }

    public View makeIndicator(String str, int i, int i2) throws Throwable {
        String string = getString(i);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.mInflater, com.ss.android.ugc.aweme.R.layout.tab_indicator, this.mTabWidget, false);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, com.ss.android.ugc.aweme.R.id.lq1)).setText(string);
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, com.ss.android.ugc.aweme.R.id.lqm)).setImageResource(i2);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static class TabEntry {
        public final Bundle args;
        public final Class<? extends Fragment> clz;
        public final int icon;
        public final String tag;
        public final int title;

        public TabEntry(String str, int i, int i2, Class<? extends Fragment> cls, Bundle bundle) {
            this.tag = str;
            this.title = i;
            this.icon = i2;
            this.clz = cls;
            this.args = bundle;
        }
    }
}
