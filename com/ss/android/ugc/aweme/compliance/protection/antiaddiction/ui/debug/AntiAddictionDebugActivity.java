package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.debug;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1319650kKu;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.debug.AntiAddictionDebugActivity;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.debug.DebugFragment;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.debug.DebugFragmentV2;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class AntiAddictionDebugActivity extends AmeSSActivity {
    public TabLayoutMediator h;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 140));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 141));
    public final Type[] c = {Type.AntiAddiction, Type.TeenMode, Type.Old};
    public final int d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ff678f");
    public final int e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#666666");
    public final int f = 20;
    public final int g = 14;
    public final C1319650kKu i = new ViewPager2.OnPageChangeCallback() { // from class: X.0kKu
        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public final void onPageSelected(int i) {
            TextView textView;
            int tabCount = ((TabLayout) this.a.a.getValue()).getTabCount();
            for (int i2 = 0; i2 < tabCount; i2++) {
                TabLayout.Tab tabAt = ((TabLayout) this.a.a.getValue()).getTabAt(i2);
                View customView = null;
                if (tabAt != null) {
                    customView = tabAt.getCustomView();
                }
                if ((customView instanceof TextView) && (textView = (TextView) customView) != null) {
                    AntiAddictionDebugActivity antiAddictionDebugActivity = this.a;
                    if (tabAt.getPosition() == i) {
                        textView.setTextSize(antiAddictionDebugActivity.f);
                        textView.setTypeface(Typeface.DEFAULT_BOLD);
                    } else {
                        textView.setTextSize(antiAddictionDebugActivity.g);
                        textView.setTypeface(Typeface.DEFAULT);
                    }
                }
            }
        }
    };

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type AntiAddiction;
        public static final Type Old;
        public static final Type TeenMode;
        public final String value;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("TeenMode", 0, "青模");
            TeenMode = type;
            Type type2 = new Type("AntiAddiction", 1, "防沉迷");
            AntiAddiction = type2;
            Type type3 = new Type("Old", 2, "老面板");
            Old = type3;
            Type[] typeArr = {type, type2, type3};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i, String str2) {
            this.value = str2;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        TabLayoutMediator tabLayoutMediator = this.h;
        if (tabLayoutMediator != null) {
            tabLayoutMediator.detach();
        }
        ((ViewPager2) this.b.getValue()).unregisterOnPageChangeCallback(this.i);
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.pro1.ant.ui.deb.AntiAddictionDebugActivity", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_debug_AntiAddictionDebugActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com6.pro1.ant.ui.deb.AntiAddictionDebugActivity", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_debug_AntiAddictionDebugActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = AntiAddictionDebugActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0a44);
        ((ViewPager2) this.b.getValue()).setOffscreenPageLimit(-1);
        ViewPager2 viewPager2 = (ViewPager2) this.b.getValue();
        final FragmentManager supportFragmentManager = getSupportFragmentManager();
        final Lifecycle lifecycle = getLifecycle();
        viewPager2.setAdapter(new FragmentStateAdapter(supportFragmentManager, lifecycle) { // from class: X.0kJB
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.a.c.length;
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            public final Fragment createFragment(int i) {
                int i2 = C1318570kJA.LIZ[this.a.c[i].ordinal()];
                if (i2 != 1 && i2 != 2) {
                    if (i2 == 3) {
                        return new DebugFragment();
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return new DebugFragmentV2(this.a.c[i]);
            }
        });
        ((ViewPager2) this.b.getValue()).registerOnPageChangeCallback(this.i);
        TabLayoutMediator tabLayoutMediator = new TabLayoutMediator((TabLayout) this.a.getValue(), (ViewPager2) this.b.getValue(), new TabLayoutMediator.TabConfigurationStrategy() { // from class: X.0kKs
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                int[][] iArr = {new int[]{android.R.attr.state_selected}, new int[0]};
                AntiAddictionDebugActivity antiAddictionDebugActivity = this.LIZ;
                ColorStateList colorStateList = new ColorStateList(iArr, new int[]{antiAddictionDebugActivity.d, antiAddictionDebugActivity.e});
                TextView textView = new TextView(this.LIZ);
                textView.setText(this.LIZ.c[i].getValue());
                textView.setTextSize(r1.g);
                textView.setTextColor(colorStateList);
                textView.setGravity(17);
                tab.setCustomView(textView);
            }
        });
        tabLayoutMediator.attach();
        this.h = tabLayoutMediator;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), AntiAddictionDebugActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
