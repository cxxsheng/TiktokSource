package com.ss.android.ugc.aweme.poi.ui;

import X.C1261510ip8;
import X.C1261570ipE;
import X.InterfaceC1485605kx;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PoiActivityDetailActivity extends AmeSSActivity implements InterfaceC1485605kx {
    public static final /* synthetic */ int a = 0;

    @Override // X.InterfaceC1485605kx
    public final int getColorMode() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.__res_0x7f010266);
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ui.PoiActivityDetailActivity", "com_ss_android_ugc_aweme_poi_ui_PoiActivityDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.ui.PoiActivityDetailActivity", "com_ss_android_ugc_aweme_poi_ui_PoiActivityDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = PoiActivityDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2865);
        String stringExtra = getIntent().getStringExtra("schema_url");
        if (stringExtra == null) {
            stringExtra = "";
        }
        AmeBaseFragment ameBaseFragment = new AmeBaseFragment() { // from class: X.0hbQ
            public static final /* synthetic */ int e = 0;
            public Map<Integer, View> c = new LinkedHashMap();
            public String d;

            @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneFullName() {
                return "com/ss/android/ugc/aweme/poi/ui/PoiActivityDetailCrossPlatformFragment";
            }

            @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneSimpleName() {
                return "PoiActivityDetailCrossPlatformFragment";
            }

            @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
            public final void onDestroyView() {
                super.onDestroyView();
                this.c.clear();
            }

            @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
            public final void onCreate(Bundle bundle2) {
                super.onCreate(bundle2);
                C08HP.LIZ("PoiActivityDetailCrossPlatformFragment");
                Bundle arguments = getArguments();
                if (arguments != null) {
                    this.d = arguments.getString("url");
                }
            }

            public final View _$_findCachedViewById(int i) {
                if (this.c == null) {
                    this.c = new LinkedHashMap();
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.c).get(Integer.valueOf(R.id.webview));
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                    View view = getView();
                    if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.webview)) != null) {
                        this.c.put(Integer.valueOf(R.id.webview), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    } else {
                        return null;
                    }
                }
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }

            @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
            public final void onViewCreated(View view, Bundle bundle2) {
                View bulletLoadingView;
                Intrinsics.checkNotNullParameter(view, "view");
                super.onViewCreated(view, bundle2);
                String str = this.d;
                if (str == null) {
                    str = "";
                }
                String string = C029G.LIZ(str).LIZIZ().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Context context = getContext();
                if (context != null && (bulletLoadingView = BulletService.createIBulletServicebyMonsterPlugin(false).getBulletLoadingView(context)) != null) {
                    ((BulletCardView) _$_findCachedViewById(R.id.webview)).setLoadingView(bulletLoadingView, 1, 0, (int) UIUtils.dip2Px(context, 80.0f), 0, 0);
                }
                IBulletContainer iBulletContainer = (IBulletContainer) _$_findCachedViewById(R.id.webview);
                Uri uri = Uri.parse(string);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                IBulletContainer.DefaultImpls.loadUri$default(iBulletContainer, uri, null, null, 6, null);
            }

            @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
            public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle2) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2863, viewGroup, false);
            }
        };
        Bundle bundle2 = new Bundle();
        bundle2.putString("url", stringExtra);
        ameBaseFragment.setArguments(bundle2);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.tr7, ameBaseFragment);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PoiActivityDetailActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
