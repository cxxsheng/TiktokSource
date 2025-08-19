package com.bytedance.android.shopping.anchorv3.matchpurchase.view;

import X.C0E5M;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C342950DPu;
import X.C342960DPv;
import X.InterfaceC338530D8u;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.shopping.anchorv3.matchpurchase.MatchPurchaseHelper;
import com.bytedance.android.shopping.anchorv3.matchpurchase.model.MatchPurchaseParams;
import com.bytedance.android.shopping.anchorv3.matchpurchase.module.MatchPurchaseActivityModule;
import com.bytedance.android.shopping.anchorv3.matchpurchase.repository.MatchPurchaseRepository;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes53.dex */
public final class MatchPurchaseActivity extends AbsActivity implements QViewModelOwner {
    public static final /* synthetic */ int d = 0;
    public final QUIManager a = new QUIManager();
    public MatchPurchaseActivityModule b;
    public ImmersionBar c;

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    static {
        BtmSDKWrapper.INSTANCE.registerPageClass(MatchPurchaseActivity.class, "a1.b7324", true);
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.__res_0x7f01012b);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        C342950DPu c342950DPu;
        super.onBackPressed();
        MatchPurchaseActivityModule matchPurchaseActivityModule = this.b;
        if (matchPurchaseActivityModule == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiModule");
            matchPurchaseActivityModule = null;
        }
        C342960DPv c342960DPv = matchPurchaseActivityModule.b;
        if (c342960DPv != null && (c342950DPu = c342960DPv.a) != null && c342950DPu.a != null) {
            MatchPurchaseRepository.LIZIZ = CollectionsKt__CollectionsKt.emptyList();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        this.a.unbind(MatchPurchaseActivityModule.class);
        ImmersionBar immersionBar = this.c;
        if (immersionBar != null) {
            immersionBar.destroy();
        }
        super.onDestroy();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        C342950DPu c342950DPu;
        super.onPause();
        MatchPurchaseActivityModule matchPurchaseActivityModule = this.b;
        if (matchPurchaseActivityModule == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiModule");
            matchPurchaseActivityModule = null;
        }
        C342960DPv c342960DPv = matchPurchaseActivityModule.b;
        if (c342960DPv != null && (c342950DPu = c342960DPv.a) != null && c342950DPu.a != null) {
            MatchPurchaseRepository.LIZIZ = CollectionsKt__CollectionsKt.emptyList();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        super.setStatusBarColor();
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        if (immersionBarWith != null) {
            immersionBarWith.transparentBar();
            immersionBarWith.statusBarDarkFont(true);
            immersionBarWith.titleBarMarginTop(R.id.i6x);
            immersionBarWith.init();
        } else {
            immersionBarWith = null;
        }
        this.c = immersionBarWith;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc.mat4.v.MatchPurchaseActivity", "com_bytedance_android_shopping_anchorv3_matchpurchase_view_MatchPurchaseActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.anc.mat4.v.MatchPurchaseActivity", "com_bytedance_android_shopping_anchorv3_matchpurchase_view_MatchPurchaseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Serializable serializableExtra;
        MatchPurchaseParams matchPurchaseParams;
        String sourceBtmToken;
        String name = MatchPurchaseActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        overridePendingTransition(R.anim.__res_0x7f01012a, R.anim.__res_0x7f010130);
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent != null) {
            serializableExtra = intent.getSerializableExtra("match_purchase_param");
        } else {
            serializableExtra = null;
        }
        if (serializableExtra instanceof MatchPurchaseParams) {
            matchPurchaseParams = (MatchPurchaseParams) serializableExtra;
        } else {
            matchPurchaseParams = null;
        }
        BtmSDKWrapper btmSDKWrapper = BtmSDKWrapper.INSTANCE;
        if (matchPurchaseParams != null) {
            sourceBtmToken = matchPurchaseParams.getSourceBtmToken();
        } else {
            sourceBtmToken = null;
        }
        btmSDKWrapper.registerBtmPageOnCreate(this, "a1.b7324", sourceBtmToken);
        C0E5M c0e5m = C0E5M.LIZ;
        MatchPurchaseHelper.LIZ.getClass();
        InterfaceC338530D8u interfaceC338530D8u = c0e5m.get(MatchPurchaseHelper.LIZIZ);
        if (interfaceC338530D8u != null) {
            interfaceC338530D8u.LIZ("render_start");
        }
        View viewInflate = PluginResourcesKt.inflate(this, R.layout.__res_0x7f0d34cf, null, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        MatchPurchaseActivityModule matchPurchaseActivityModule = new MatchPurchaseActivityModule((ViewGroup) viewInflate);
        this.b = matchPurchaseActivityModule;
        this.a.init(matchPurchaseActivityModule, this);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, this.a.rootView());
        this.a.bind(MatchPurchaseActivityModule.class, matchPurchaseParams);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MatchPurchaseActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
