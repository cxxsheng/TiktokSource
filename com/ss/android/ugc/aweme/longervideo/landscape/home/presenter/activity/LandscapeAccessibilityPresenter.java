package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes44.dex */
public final class LandscapeAccessibilityPresenter extends LandscapeActivityBasePresenter {
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 340));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 341));

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter
    public final void Z() {
        AccessibilityManager accessibilityManager;
        b0(0);
        Context context = AppContextManager.INSTANCE.getApplicationContext();
        AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener = (AccessibilityManager.AccessibilityStateChangeListener) this.g.getValue();
        AccessibilityManager.TouchExplorationStateChangeListener accessibilityTouchExplorationStateChangeListener = (AccessibilityManager.TouchExplorationStateChangeListener) this.h.getValue();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accessibilityStateChangeListener, "accessibilityStateChangeListener");
        Intrinsics.checkNotNullParameter(accessibilityTouchExplorationStateChangeListener, "accessibilityTouchExplorationStateChangeListener");
        try {
            Object systemService = context.getSystemService("accessibility");
            if ((systemService instanceof AccessibilityManager) && (accessibilityManager = (AccessibilityManager) systemService) != null) {
                accessibilityManager.addAccessibilityStateChangeListener(accessibilityStateChangeListener);
                accessibilityManager.addTouchExplorationStateChangeListener(accessibilityTouchExplorationStateChangeListener);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon.lan.com.CommonExtKt", "registerAccessibilityStateChange", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        AccessibilityManager accessibilityManager;
        super.onUnBind();
        Context context = AppContextManager.INSTANCE.getApplicationContext();
        AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener = (AccessibilityManager.AccessibilityStateChangeListener) this.g.getValue();
        AccessibilityManager.TouchExplorationStateChangeListener accessibilityTouchExplorationStateChangeListener = (AccessibilityManager.TouchExplorationStateChangeListener) this.h.getValue();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accessibilityStateChangeListener, "accessibilityStateChangeListener");
        Intrinsics.checkNotNullParameter(accessibilityTouchExplorationStateChangeListener, "accessibilityTouchExplorationStateChangeListener");
        try {
            Object systemService = context.getSystemService("accessibility");
            if ((systemService instanceof AccessibilityManager) && (accessibilityManager = (AccessibilityManager) systemService) != null) {
                accessibilityManager.removeAccessibilityStateChangeListener(accessibilityStateChangeListener);
                accessibilityManager.removeTouchExplorationStateChangeListener(accessibilityTouchExplorationStateChangeListener);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon.lan.com.CommonExtKt", "unregisterAccessibilityStateChange", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void b0(int i) {
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() || ComplianceServiceProvider.businessService().isGuestMode()) {
            U().a.setValue(Boolean.FALSE);
        } else {
            BuildersKt__Builders_commonKt.launch$default(QPresenterKt.LIZ(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LandscapeAccessibilityPresenter$onAccessAbilityChange$1(this, i, null), 2, null);
        }
    }
}
