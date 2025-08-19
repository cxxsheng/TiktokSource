package com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.page;

import X.C0XE4;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1309504xe;
import X.C394890FTo;
import X.C395020FUb;
import X.InterfaceC390170FBk;
import Y.ACListenerS40S0100000_2;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.ServiceAccount;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.api.CommonSubscribeApi;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.api.bean.SubscribeManageResponse;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.CommonSubscribeChangeObserverManager;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.framework.CommonSubscribeServiceAccountAdapter;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.viewmodel.CommonSubscribeManageViewModel;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import io.reactivex.disposables.Disposable;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class CommonSubscribeManageActivity extends C0XE4 {
    public final Lazy a = IMExtKt.LJIIIZ(new ALambdaS839S0100000_8(this, 140));
    public final Lazy b = IMExtKt.LJIIIZ(new ALambdaS839S0100000_8(this, 139));

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d1531;
    }

    public final CommonSubscribeManageViewModel X3() {
        return (CommonSubscribeManageViewModel) this.a.getValue();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = X3().j;
        if (disposable != null) {
            disposable.dispose();
        }
        Lazy lazy = CommonSubscribeChangeObserverManager.LIZ;
        CommonSubscribeChangeObserverManager.LIZJ((C394890FTo) this.b.getValue());
        ImmersionBar.with(this).destroy();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.com60.ui.pag.CommonSubscribeManageActivity", "com_ss_android_ugc_aweme_homepage_commonsubscribe_ui_page_CommonSubscribeManageActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ho.com60.ui.pag.CommonSubscribeManageActivity", "com_ss_android_ugc_aweme_homepage_commonsubscribe_ui_page_CommonSubscribeManageActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [X.0FBm] */
    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        Object obj;
        ViewGroup.LayoutParams layoutParams;
        String name = CommonSubscribeManageActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        CommonSubscribeManageViewModel commonSubscribeManageViewModelX3 = X3();
        commonSubscribeManageViewModelX3.a = new WeakReference<>(this);
        commonSubscribeManageViewModelX3.b = "notice_manage_page";
        Intent intent = getIntent();
        if (intent != null) {
            stringExtra = intent.getStringExtra("enter_from");
        } else {
            stringExtra = null;
        }
        commonSubscribeManageViewModelX3.c = stringExtra;
        Intent intent2 = getIntent();
        if (intent2 != null) {
            GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent2, "bundle");
        }
        ((LiveData) X3().e.getValue()).observe(this, new C1309504xe(new ALambdaS892S0100000_8(this, 167)));
        ((LiveData) X3().f.getValue()).observe(this, new C1309504xe(new ALambdaS892S0100000_8(this, 168)));
        View viewFindViewById = findViewById(R.id.status_bar);
        if (viewFindViewById != null && (layoutParams = viewFindViewById.getLayoutParams()) != null) {
            layoutParams.height = StatusBarUtil.getStatusBarHeight();
        }
        StatusBarUtils.setTransparentSystemUI(this);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
        View viewFindViewById2 = findViewById(R.id.iv_back);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 2312));
        }
        final CommonSubscribeManageViewModel commonSubscribeManageViewModelX32 = X3();
        commonSubscribeManageViewModelX32.getClass();
        commonSubscribeManageViewModelX32.j = CommonSubscribeApi.LIZIZ(new InterfaceC390170FBk<SubscribeManageResponse>() { // from class: X.0FBm
            @Override // X.InterfaceC390170FBk
            public final void onFailure(Throwable th) {
                ((LiveData) commonSubscribeManageViewModelX32.f.getValue()).setValue(Boolean.TRUE);
            }

            @Override // X.InterfaceC390170FBk
            public final void onSuccess(SubscribeManageResponse subscribeManageResponse) {
                List<ServiceAccount> listLJJLIIIJLJLI;
                List<ServiceAccount> listLJJLIIIJLLLLLLLZ;
                SubscribeManageResponse subscribeManageResponse2 = subscribeManageResponse;
                if (subscribeManageResponse2 == null || (((listLJJLIIIJLJLI = subscribeManageResponse2.LJJLIIIJLJLI()) == null || listLJJLIIIJLJLI.isEmpty()) && ((listLJJLIIIJLLLLLLLZ = subscribeManageResponse2.LJJLIIIJLLLLLLLZ()) == null || listLJJLIIIJLLLLLLLZ.isEmpty()))) {
                    ((LiveData) commonSubscribeManageViewModelX32.f.getValue()).setValue(Boolean.TRUE);
                } else {
                    ((LiveData) commonSubscribeManageViewModelX32.e.getValue()).setValue(subscribeManageResponse2);
                }
            }
        });
        Lazy lazy = CommonSubscribeChangeObserverManager.LIZ;
        Object listener = this.b.getValue();
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator it = ((CopyOnWriteArrayList) CommonSubscribeChangeObserverManager.LIZJ.getValue()).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            SoftReference softReference = (SoftReference) it.next();
            if (softReference != null) {
                obj = softReference.get();
            } else {
                obj = null;
            }
            if (Intrinsics.areEqual(obj, listener)) {
                return;
            }
        }
        ((CopyOnWriteArrayList) CommonSubscribeChangeObserverManager.LIZJ.getValue()).add(new SoftReference(listener));
    }

    public final void Y3(final RecyclerView recyclerView, List<ServiceAccount> list) {
        if (recyclerView != null) {
            CommonSubscribeServiceAccountAdapter commonSubscribeServiceAccountAdapter = new CommonSubscribeServiceAccountAdapter(recyclerView, list, X3());
            C395020FUb c395020FUb = C395020FUb.LIZ;
            final ALambdaS533S0200000_8 aLambdaS533S0200000_8 = new ALambdaS533S0200000_8(this, commonSubscribeServiceAccountAdapter, 28);
            c395020FUb.getClass();
            recyclerView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.07pQ
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    recyclerView.removeOnLayoutChangeListener(this);
                    aLambdaS533S0200000_8.invoke();
                }
            });
            recyclerView.setAdapter(commonSubscribeServiceAccountAdapter);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.setNestedScrollingEnabled(false);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CommonSubscribeManageActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
