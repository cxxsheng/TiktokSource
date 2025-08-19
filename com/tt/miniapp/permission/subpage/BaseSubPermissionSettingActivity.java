package com.tt.miniapp.permission.subpage;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity;
import com.tt.miniapp.permission.AuthorizeConfig;
import com.tt.miniapp.permission.PermissionRequester;
import com.tt.miniapp.permission.PermissionViewHelper;
import com.tt.miniapp.view.AppbrandSwitch;
import com.tt.miniapp.view.SubPageTitleBarKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public class BaseSubPermissionSettingActivity extends TriggerMiniAppOnStopBaseActivity implements CompoundButton.OnCheckedChangeListener {
    public static final Companion Companion = new Companion();
    public boolean mHasMainSwitch;
    public boolean mHasPermission;
    public TextView mNoPermissionText;
    public ScrollView mScrollView;
    public LinearLayout permissionRoot;
    public ViewGroup rootView;
    public AuthorizeConfig.SubPagePermissionConfig subPageConfig;
    public BdpTitleBar titleBar;
    public final Lazy permissionRequester$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 639));
    public final Lazy viewHelper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 641));
    public final Lazy sp$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 640));

    public static final class Companion {
    }

    public void com_tt_miniapp_permission_subpage_BaseSubPermissionSettingActivity__onStop$___twin___() {
        super.onStop();
    }

    public Boolean isSwitchOriginChecked(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return null;
    }

    @Override // com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity, com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_tt_miniapp_permission_subpage_BaseSubPermissionSettingActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity, com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_tt_miniapp_permission_subpage_BaseSubPermissionSettingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public void setSwitchToggle(AppbrandSwitch appbrandSwitch) {
        Intrinsics.checkNotNullParameter(appbrandSwitch, "switch");
    }

    public final boolean getMHasPermission() {
        return this.mHasPermission;
    }

    public void initViewData() {
        initRealView();
    }

    @Override // com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity
    public boolean isAutoSizeChangeAdapter() {
        return WindowAdapterUtil.isLargeScreenAndABOpen();
    }

    private final SharedPreferences getSp() {
        return (SharedPreferences) this.sp$delegate.getValue();
    }

    public final ScrollView getMScrollView() {
        ScrollView scrollView = this.mScrollView;
        if (scrollView != null) {
            return scrollView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mScrollView");
        return null;
    }

    public final PermissionRequester getPermissionRequester() {
        return (PermissionRequester) this.permissionRequester$delegate.getValue();
    }

    public final AuthorizeConfig.SubPagePermissionConfig getSubPageConfig() {
        AuthorizeConfig.SubPagePermissionConfig subPagePermissionConfig = this.subPageConfig;
        if (subPagePermissionConfig != null) {
            return subPagePermissionConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("subPageConfig");
        return null;
    }

    public final PermissionViewHelper getViewHelper() {
        return (PermissionViewHelper) this.viewHelper$delegate.getValue();
    }

    public void initRealView() {
        BdpPool.postMain(new ALambdaS842S0100000_11(this, 638));
    }

    private final void initTitleBar() {
        final BdpTitleBar bdpTitleBarInitSubPageTitleBar = SubPageTitleBarKt.initSubPageTitleBar(this, getSubPageConfig().getTitle(), new ALambdaS895S0100000_11(this, 141));
        if (!bdpTitleBarInitSubPageTitleBar.N) {
            TimonTransmit.android_view_View_post(bdpTitleBarInitSubPageTitleBar, new Runnable() { // from class: X.0J7Q
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BdpTitleBar bdpTitleBar = bdpTitleBarInitSubPageTitleBar;
                    TextView textView = bdpTitleBar.z;
                    if (bdpTitleBar.a) {
                        int compoundDrawablePadding = (bdpTitleBar.D.getBounds().right - bdpTitleBar.D.getBounds().left) + textView.getCompoundDrawablePadding();
                        int iCoerceAtLeast = (RangesKt___RangesKt.coerceAtLeast(bdpTitleBar.getLeftContainer().getWidth(), bdpTitleBar.getCapsuleContainer().getWidth()) - compoundDrawablePadding) - textView.getCompoundDrawablePadding();
                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
                        layoutParams.setMarginStart(iCoerceAtLeast);
                        layoutParams.setMarginEnd(iCoerceAtLeast);
                        textView.setGravity(16);
                        layoutParams.addRule(14);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
                        textView.setCompoundDrawablesRelative(bdpTitleBar.D, null, null, null);
                        textView.setPaddingRelative(0, 0, compoundDrawablePadding, 0);
                    }
                }
            });
        }
        this.titleBar = bdpTitleBarInitSubPageTitleBar;
        ViewGroup viewGroup = this.rootView;
        BdpTitleBar bdpTitleBar = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup = null;
        }
        BdpTitleBar bdpTitleBar2 = this.titleBar;
        if (bdpTitleBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
        } else {
            bdpTitleBar = bdpTitleBar2;
        }
        viewGroup.addView(bdpTitleBar.getRootView(), 0);
    }

    public final void initPermission() {
        PermissionViewHelper viewHelper = getViewHelper();
        LinearLayout linearLayout = this.permissionRoot;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionRoot");
            linearLayout = null;
        }
        LinearLayout linearLayoutCreateGroupView = viewHelper.createGroupView(linearLayout, getSubPageConfig().getDescription());
        initPermissionList(linearLayoutCreateGroupView);
        if (this.mHasPermission) {
            LinearLayout linearLayout3 = this.permissionRoot;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("permissionRoot");
            } else {
                linearLayout2 = linearLayout3;
            }
            linearLayout2.addView(linearLayoutCreateGroupView);
        }
    }

    private final void initView() {
        ViewGroup viewGroup = this.rootView;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.no2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "rootView.findViewById(R.…oapp_m_permission_scroll)");
        setMScrollView((ScrollView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        ViewGroup viewGroup3 = this.rootView;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.nod);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "rootView.findViewById(R.…oapp_m_no_permission_tip)");
        this.mNoPermissionText = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup viewGroup4 = this.rootView;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            viewGroup2 = viewGroup4;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.q34);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "rootView.findViewById(R.…m_layout_permission_root)");
        this.permissionRoot = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        initViewData();
    }

    @Override // com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.appbase.base.language.LanguageChangeListener
    public void onLanguageChange() {
        ViewGroup viewGroup = this.rootView;
        BdpTitleBar bdpTitleBar = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup = null;
        }
        BdpTitleBar bdpTitleBar2 = this.titleBar;
        if (bdpTitleBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            bdpTitleBar2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, bdpTitleBar2.getRootView());
        this.titleBar = SubPageTitleBarKt.initSubPageTitleBar(this, getSubPageConfig().getTitle(), new ALambdaS895S0100000_11(this, 142));
        ViewGroup viewGroup2 = this.rootView;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup2 = null;
        }
        BdpTitleBar bdpTitleBar3 = this.titleBar;
        if (bdpTitleBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
        } else {
            bdpTitleBar = bdpTitleBar3;
        }
        viewGroup2.addView(bdpTitleBar.getRootView(), 0);
    }

    public final void updatePermissionView() {
        String appName;
        IAppInfo appInfo;
        if (!this.mHasPermission && !this.mHasMainSwitch) {
            getMScrollView().setVisibility(8);
            TextView textView = this.mNoPermissionText;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNoPermissionText");
                textView = null;
            }
            textView.setVisibility(0);
            TextView textView2 = this.mNoPermissionText;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNoPermissionText");
                textView2 = null;
            }
            Object[] objArr = new Object[1];
            BdpAppContext bdpAppContext = this.mAppContext;
            if (bdpAppContext == null || (appInfo = bdpAppContext.getAppInfo()) == null || (appName = appInfo.getAppName()) == null) {
                appName = "";
            }
            objArr[0] = appName;
            textView2.setText(getString(R.string.__res_0x7f115957, objArr));
        }
    }

    public final void initMainSwitch() {
        boolean z;
        boolean zBooleanValue;
        Boolean boolValueOf;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        AuthorizeConfig.SubPermissionConfig mainSwitch = getSubPageConfig().getMainSwitch();
        if (mainSwitch != null) {
            View viewFindViewById = findViewById(R.id.qfd);
            if (getSubPageConfig().getSubTitle().length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                PermissionViewHelper viewHelper = getViewHelper();
                LinearLayout linearLayout = this.permissionRoot;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("permissionRoot");
                    linearLayout = null;
                }
                LinearLayout linearLayoutCreateGroupView = viewHelper.createGroupView(linearLayout, getSubPageConfig().getSubTitle());
                ViewGroup viewGroup = this.rootView;
                if (viewGroup == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    viewGroup = null;
                }
                viewGroup.addView(linearLayoutCreateGroupView, 1);
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.topMargin = 0;
                }
            }
            viewFindViewById.setBackground(ResUtils.getDrawable(R.drawable.__res_0x7f0846c0));
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById, R.id.nn__res_0x7f0a5bbb)).setText(mainSwitch.getName());
            String description = mainSwitch.getDescription();
            if (description != null && (!StringsKt__StringsKt.isBlank(description))) {
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById, R.id.q2n);
                textView.setText(description);
                textView.setVisibility(0);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById, R.id.no3);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "view.findViewById(R.id.m…oapp_m_permission_switch)");
            AppbrandSwitch appbrandSwitch = (AppbrandSwitch) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(mainSwitch.getScope());
            sb.append("_mainSwitch");
            String strRelease = StringBuilderCache.release(sb);
            appbrandSwitch.setTag(strRelease);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(appbrandSwitch, this);
            Boolean boolIsSwitchOriginChecked = isSwitchOriginChecked(strRelease);
            if (boolIsSwitchOriginChecked != null) {
                zBooleanValue = boolIsSwitchOriginChecked.booleanValue();
            } else {
                SharedPreferences sp = getSp();
                if (sp != null && (boolValueOf = Boolean.valueOf(sp.getBoolean(strRelease, false))) != null) {
                    zBooleanValue = boolValueOf.booleanValue();
                } else {
                    zBooleanValue = false;
                }
            }
            ScrollView mScrollView = getMScrollView();
            if (zBooleanValue) {
                i = 0;
            } else {
                i = 8;
            }
            mScrollView.setVisibility(i);
            appbrandSwitch.setChecked(zBooleanValue);
            this.mHasMainSwitch = true;
            setSwitchToggle(appbrandSwitch);
            viewFindViewById.setVisibility(0);
        }
    }

    public final void setMHasPermission(boolean z) {
        this.mHasPermission = z;
    }

    public final void setMScrollView(ScrollView scrollView) {
        Intrinsics.checkNotNullParameter(scrollView, "<set-?>");
        this.mScrollView = scrollView;
    }

    public final void setSubPageConfig(AuthorizeConfig.SubPagePermissionConfig subPagePermissionConfig) {
        Intrinsics.checkNotNullParameter(subPagePermissionConfig, "<set-?>");
        this.subPageConfig = subPagePermissionConfig;
    }

    public static void com_tt_miniapp_permission_subpage_BaseSubPermissionSettingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(BaseSubPermissionSettingActivity baseSubPermissionSettingActivity) {
        baseSubPermissionSettingActivity.com_tt_miniapp_permission_subpage_BaseSubPermissionSettingActivity__onStop$___twin___();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(baseSubPermissionSettingActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.per.sub1.BaseSubPermissionSettingActivity", "com_tt_miniapp_permission_subpage_BaseSubPermissionSettingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public Boolean getPermissionBooleanResult(String scope) {
        SharedPreferences sp;
        Intrinsics.checkNotNullParameter(scope, "scope");
        SharedPreferences sp2 = getSp();
        boolean z = false;
        if (sp2 != null && sp2.contains(scope)) {
            z = true;
        }
        if (!z || (sp = getSp()) == null) {
            return null;
        }
        return Boolean.valueOf(sp.getBoolean(scope, true));
    }

    public String getPermissionStringResult(String key) {
        SharedPreferences sp;
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences sp2 = getSp();
        boolean z = false;
        if (sp2 != null && sp2.contains(key)) {
            z = true;
        }
        if (!z || (sp = getSp()) == null) {
            return null;
        }
        return sp.getString(key, null);
    }

    public void com_tt_miniapp_permission_subpage_BaseSubPermissionSettingActivity__onCreate$___twin___(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            return;
        }
        String stringExtra = intent.getStringExtra("scope");
        if (stringExtra != null && !StringsKt__StringsKt.isBlank(stringExtra)) {
            BdpAppContext bdpAppContext = this.mAppContext;
            if (bdpAppContext == null) {
                finish();
                return;
            }
            AuthorizeConfig.SubPagePermissionConfig subPagePermissionConfig = new AuthorizeConfig(bdpAppContext).getSubPagePermissionConfig(stringExtra);
            if (subPagePermissionConfig == null) {
                finish();
                return;
            }
            setSubPageConfig(subPagePermissionConfig);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d24b9);
            View viewFindViewById = findViewById(R.id.phw);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
            this.rootView = (ViewGroup) viewFindViewById;
            getViewHelper().initWindow();
            initTitleBar();
            initView();
            return;
        }
        finish();
    }

    public void initPermissionList(LinearLayout group) {
        Intrinsics.checkNotNullParameter(group, "group");
        List<AuthorizeConfig.SubPermissionConfig> subPermission = getSubPageConfig().getSubPermission();
        ArrayList arrayList = new ArrayList();
        for (Object obj : subPermission) {
            AuthorizeConfig.SubPermissionConfig subPermissionConfig = (AuthorizeConfig.SubPermissionConfig) obj;
            SharedPreferences sp = getSp();
            if (sp != null && sp.contains(subPermissionConfig.getScope())) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View viewCreatePermissionView$default = createPermissionView$default(this, group, (AuthorizeConfig.SubPermissionConfig) next, null, 4, null);
            if (i != 0) {
                getViewHelper().addPermissionView(group, getViewHelper().createDividerView(), -1);
            }
            this.mHasPermission = true;
            getViewHelper().addPermissionView(group, viewCreatePermissionView$default, -1);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCreatePermissionView$default, R.id.no3);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "view.findViewById(R.id.m…oapp_m_permission_switch)");
            setSwitchToggle((AppbrandSwitch) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            i = i2;
        }
    }

    public void recordPermissionBooleanResult(String scope, boolean z) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        Intrinsics.checkNotNullParameter(scope, "scope");
        SharedPreferences sp = getSp();
        if (sp != null && (editorEdit = sp.edit()) != null && (editorPutBoolean = editorEdit.putBoolean(scope, z)) != null) {
            editorPutBoolean.apply();
        }
    }

    public static void com_tt_miniapp_permission_subpage_BaseSubPermissionSettingActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(BaseSubPermissionSettingActivity baseSubPermissionSettingActivity, Bundle bundle) {
        String name = baseSubPermissionSettingActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(baseSubPermissionSettingActivity.getSupportFragmentManager());
        }
        baseSubPermissionSettingActivity.com_tt_miniapp_permission_subpage_BaseSubPermissionSettingActivity__onCreate$___twin___(bundle);
    }

    public void recordPermissionStringResult(String key, String value) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        SharedPreferences sp = getSp();
        if (sp != null && (editorEdit = sp.edit()) != null && (editorPutString = editorEdit.putString(key, value)) != null) {
            editorPutString.apply();
        }
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        Object tag;
        Object tag2;
        String string;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCheckedChanged, button:");
        sb.append(compoundButton);
        sb.append(", tag:");
        if (compoundButton != null) {
            tag = compoundButton.getTag();
        } else {
            tag = null;
        }
        sb.append(tag);
        sb.append(", isCheck:");
        sb.append(z);
        int i = 0;
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.d("BaseSubPermissionSettingActivity", objArr);
        if (compoundButton != null && (tag2 = compoundButton.getTag()) != null && (string = tag2.toString()) != null) {
            if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "mainSwitch", false, 2, (Object) null)) {
                ScrollView mScrollView = getMScrollView();
                if (!z) {
                    i = 8;
                }
                mScrollView.setVisibility(i);
                recordPermissionBooleanResult(string, z);
                return;
            }
            recordPermissionBooleanResult(string, z);
        }
    }

    private final View createPermissionView(ViewGroup viewGroup, AuthorizeConfig.SubPermissionConfig subPermissionConfig, String str) throws Throwable {
        Boolean boolValueOf;
        boolean zBooleanValue = false;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getLayoutInflater(), R.layout.__res_0x7f0d24ea, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "layoutInflater.inflate(R…on_item_new, root, false)");
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nn__res_0x7f0a5bbb)).setText(subPermissionConfig.getName());
        String description = subPermissionConfig.getDescription();
        if (description != null && (!StringsKt__StringsKt.isBlank(description))) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q2n);
            textView.setText(description);
            textView.setVisibility(0);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.no3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "view.findViewById(R.id.m…oapp_m_permission_switch)");
        AppbrandSwitch appbrandSwitch = (AppbrandSwitch) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (str == null) {
            str = subPermissionConfig.getScope();
        }
        appbrandSwitch.setTag(str);
        Boolean boolIsSwitchOriginChecked = isSwitchOriginChecked(str);
        if (boolIsSwitchOriginChecked != null) {
            zBooleanValue = boolIsSwitchOriginChecked.booleanValue();
        } else {
            SharedPreferences sp = getSp();
            if (sp != null && (boolValueOf = Boolean.valueOf(sp.getBoolean(str, false))) != null) {
                zBooleanValue = boolValueOf.booleanValue();
            }
        }
        appbrandSwitch.setChecked(zBooleanValue);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(appbrandSwitch, this);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* synthetic */ View createPermissionView$default(BaseSubPermissionSettingActivity baseSubPermissionSettingActivity, ViewGroup viewGroup, AuthorizeConfig.SubPermissionConfig subPermissionConfig, String str, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                str = null;
            }
            return baseSubPermissionSettingActivity.createPermissionView(viewGroup, subPermissionConfig, str);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createPermissionView");
    }
}
