package com.ss.android.ugc.aweme.im.contactpicker;

import X.AbstractC1866010yY8;
import X.C0FEJ;
import X.C1261510ip8;
import X.C1261570ipE;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.LifecycleObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.contactpicker.ContactPickerActivity;
import com.ss.android.ugc.aweme.im.contactpicker.ContactPickerPageContainerBlock;
import com.ss.android.ugc.aweme.im.contactpicker.ContactPickerTitleBlock;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class ContactPickerActivity extends BaseImSlideActivity {
    public static final BoundedMap g = new BoundedMap(3);
    public String d;
    public boolean e;
    public boolean f;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "contact_picker";
    }

    /* loaded from: classes.dex */
    public static final class BoundedMap<K, V> extends LinkedHashMap<K, V> {
        public final int maxSize;

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
            return (Set<Map.Entry<K, V>>) getEntries();
        }

        public /* bridge */ Set<Map.Entry<Object, Object>> getEntries() {
            return super.entrySet();
        }

        public /* bridge */ Set<Object> getKeys() {
            return super.keySet();
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        public /* bridge */ Collection<Object> getValues() {
            return super.values();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<K> keySet() {
            return (Set<K>) getKeys();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Collection<V> values() {
            return (Collection<V>) getValues();
        }

        public BoundedMap(int i) {
            super(i, 0.75f, true);
            this.maxSize = i;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public V put(K k, V v) {
            if (size() >= this.maxSize) {
                Set<K> setKeySet = keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                remove(CollectionsKt___CollectionsKt.first(setKeySet));
            }
            return (V) super.put(k, v);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        if (this.f) {
            overridePendingTransition(R.anim.__res_0x7f01019e, R.anim.__res_0x7f0101a3);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.__res_0x7f060004);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        String str;
        C0FEJ c0fej;
        LifecycleObserver lifecycleObserver;
        super.onDestroy();
        if (!this.e && (str = this.d) != null && (c0fej = (C0FEJ) g.remove(str)) != null && (lifecycleObserver = c0fej.LJ) != null) {
            getLifecycle().removeObserver(lifecycleObserver);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.contactpicker.ContactPickerActivity", "com_ss_android_ugc_aweme_im_contactpicker_ContactPickerActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.contactpicker.ContactPickerActivity", "com_ss_android_ugc_aweme_im_contactpicker_ContactPickerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        this.e = true;
        String str = this.d;
        if (str != null) {
            FragmentBundleDataDelegateKt.put(outState, "params_key", str);
        }
        super.onSaveInstanceState(outState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        boolean booleanExtra;
        LifecycleObserver lifecycleObserver;
        String name = ContactPickerActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1734);
        this.e = false;
        if (bundle == null || (stringExtra = bundle.getString("params_key")) == null) {
            stringExtra = getIntent().getStringExtra("params_key");
        }
        this.d = stringExtra;
        if (bundle != null) {
            booleanExtra = bundle.getBoolean("need_bottom_in_anima");
        } else {
            booleanExtra = getIntent().getBooleanExtra("need_bottom_in_anima", false);
        }
        this.f = booleanExtra;
        if (this.d == null) {
            IMLog2.LIZJ(IMModuleTag.CONTACT_PICKER, "ContactPickerActivity paramsKey is null");
            finish();
            return;
        }
        if (booleanExtra) {
            overridePendingTransition(R.anim.__res_0x7f0101a2, R.anim.__res_0x7f01019e);
        }
        C0FEJ c0fej = (C0FEJ) g.get(this.d);
        if (c0fej != null && (lifecycleObserver = c0fej.LJ) != null) {
            getLifecycle().addObserver(lifecycleObserver);
        }
        IMExtKt.setHeight(findViewById(R.id.status_bar), StatusBarUtil.getStatusBarHeight());
        if (getSupportFragmentManager().findFragmentByTag("ContactPickerFragment") != null) {
            return;
        }
        AbstractC1866010yY8 abstractC1866010yY8 = new AbstractC1866010yY8() { // from class: X.0FYZ
            public String e;
            public C0FEJ f;
            public C396070FYc g;

            @Override // X.AbstractC1866010yY8
            public final String CV() {
                return "contact_picker";
            }

            @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneFullName() {
                return "com/ss/android/ugc/aweme/im/contactpicker/ContactPickerFragment";
            }

            @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneSimpleName() {
                return "ContactPickerFragment";
            }

            @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.ui.IBackClick
            public final boolean handleBackPress() {
                C396070FYc c396070FYc = this.g;
                if (c396070FYc != null) {
                    return c396070FYc.LIZ.LJJ();
                }
                return false;
            }

            @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
            public final void onSaveInstanceState(Bundle outState) {
                Intrinsics.checkNotNullParameter(outState, "outState");
                super.onSaveInstanceState(outState);
                FragmentBundleDataDelegateKt.put(outState, "params_key", this.e);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
            public final void onCreate(Bundle bundle2) {
                String string;
                super.onCreate(bundle2);
                if (bundle2 == null || (string = bundle2.getString("params_key")) == null) {
                    Bundle arguments = getArguments();
                    if (arguments != null) {
                        string = arguments.getString("params_key");
                    } else {
                        string = null;
                    }
                }
                this.e = string;
                if (string == null) {
                    IMLog2.LJIIJ(IMModuleTag.CONTACT_PICKER, "ContactPickerFragment paramsKey is null", null);
                    FragmentActivity activity = getActivity();
                    if (activity != null) {
                        activity.finish();
                        return;
                    }
                    return;
                }
                this.f = (C0FEJ) ContactPickerActivity.g.get(string);
            }

            @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
            public final void onViewCreated(View view, Bundle bundle2) {
                Intrinsics.checkNotNullParameter(view, "view");
                super.onViewCreated(view, bundle2);
                C396070FYc c396070FYc = this.g;
                if (c396070FYc != null) {
                    FragmentActivity fragmentActivity = c396070FYc.LIZIZ;
                    if (fragmentActivity != null) {
                        fragmentActivity.getLifecycle().addObserver(c396070FYc.LIZ);
                    }
                    Fragment fragment = c396070FYc.LIZJ;
                    if (fragment != null) {
                        fragment.getLifecycle().addObserver(c396070FYc.LIZ);
                    }
                }
            }

            @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
            public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle2) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                C0FEJ c0fej2 = this.f;
                if (c0fej2 == null) {
                    return null;
                }
                C0FDY c0fdy = new C0FDY();
                ContactPickerTitleBlock contactPickerTitleBlock = new ContactPickerTitleBlock(c0fej2.LIZ, c0fej2.LIZIZ);
                contactPickerTitleBlock.f = R.id.k56;
                ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(0, -2);
                layoutParams.topToTop = 0;
                layoutParams.startToStart = 0;
                layoutParams.endToEnd = 0;
                c0fdy.LJJIIJZLJL(contactPickerTitleBlock, layoutParams, true);
                ContactPickerPageContainerBlock contactPickerPageContainerBlock = new ContactPickerPageContainerBlock(c0fej2);
                contactPickerPageContainerBlock.f = R.id.k53;
                ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(0, 0);
                layoutParams2.topToBottom = R.id.k56;
                layoutParams2.bottomToBottom = 0;
                layoutParams2.startToStart = 0;
                layoutParams2.endToEnd = 0;
                c0fdy.LJJIIJZLJL(contactPickerPageContainerBlock, layoutParams2, true);
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                C396080FYd c396080FYd = new C396080FYd(c0fdy, contextRequireContext);
                c396080FYd.LIZLLL = this;
                this.g = c396080FYd.LIZ();
                return c0fdy.LJJIJIIJIL();
            }
        };
        Bundle bundle2 = new Bundle();
        bundle2.putString("params_key", this.d);
        abstractC1866010yY8.setArguments(bundle2);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.hkp, abstractC1866010yY8, "ContactPickerFragment");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ContactPickerActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
