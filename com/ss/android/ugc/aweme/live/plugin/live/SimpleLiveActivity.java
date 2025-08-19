package com.ss.android.ugc.aweme.live.plugin.live;

import X.AbstractC280870Ass;
import X.C0B0L;
import X.C0BEE;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1EWD;
import X.C280880Ast;
import X.C280900Asv;
import X.C280950At0;
import X.C280970At2;
import X.C917630ZsU;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SimpleLiveActivity extends AmeSSActivity {
    public static final /* synthetic */ int c = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(342));
    public final TransmitHandler b;

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        QmiHandler.removeCallbacksAndMessages2(this.b, null);
        super.onDestroy();
        Object value = this.a.getValue();
        value.getClass();
        EventBusWrapper.unregister(value);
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

    public SimpleLiveActivity() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SimpleLiveActivity_<init>_handler");
        this.b = transmitHandler;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.plu.l.SimpleLiveActivity", "com_ss_android_ugc_aweme_live_plugin_live_SimpleLiveActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.l.plu.l.SimpleLiveActivity", "com_ss_android_ugc_aweme_live_plugin_live_SimpleLiveActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object objCreateFailure;
        String queryParameter;
        Fragment fragmentCreateLiteFragment;
        Bundle enterLiveExtra;
        String string;
        Bundle enterLiveExtra2;
        String name = SimpleLiveActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        try {
            C280950At0.LIZ();
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0112);
            Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(getIntent(), "LiveLiteFragment_origin_bundle");
            long longExtra = getIntent().getLongExtra("key_room_id", 0L);
            if (longExtra == 0) {
                finish();
            } else {
                String stringExtra = getIntent().getStringExtra("LiveLiteFragmenit_origin_url");
                if (stringExtra == null) {
                    stringExtra = "";
                }
                try {
                    objCreateFailure = Uri.parse(stringExtra);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.plu.l.SimpleLiveActivity", "bid", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                String queryParameter2 = null;
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                Uri uri = (Uri) objCreateFailure;
                if (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra == null || (((enterLiveExtra2 = RoomBundleUtilsKt.getEnterLiveExtra(bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra)) == null || (queryParameter = enterLiveExtra2.getString("enter_from_merge")) == null) && (queryParameter = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getString("enter_from_merge")) == null)) {
                    if (uri != null) {
                        queryParameter = uri.getQueryParameter("enter_from_merge");
                    } else {
                        queryParameter = null;
                    }
                }
                if (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra != null && (((enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra)) != null && (string = enterLiveExtra.getString("enter_method")) != null) || (string = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getString("enter_method")) != null)) {
                    queryParameter2 = string;
                } else if (uri != null) {
                    queryParameter2 = uri.getQueryParameter("enter_method");
                }
                ((C0B0L) this.a.getValue()).LIZIZ = queryParameter;
                ((C0B0L) this.a.getValue()).LIZJ = queryParameter2;
                if (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra == null) {
                    fragmentCreateLiteFragment = C280950At0.LIZ().createLiteFragment(this, stringExtra);
                } else {
                    fragmentCreateLiteFragment = C280950At0.LIZ().createLiteFragment(this, longExtra, bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra);
                }
                FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                fragmentTransactionBeginTransaction.add(R.id.jja, fragmentCreateLiteFragment);
                fragmentCreateLiteFragment.setUserVisibleHint(true);
                fragmentTransactionBeginTransaction.commit();
            }
            C0B0L c0b0l = (C0B0L) this.a.getValue();
            if (!c0b0l.LIZ) {
                c0b0l.LIZ = true;
                C280950At0.LIZJ = c0b0l.LIZLLL;
                c0b0l.LIZ((LivePluginLoadHelper$start$1) new Function1<Map<String, String>, Unit>() { // from class: com.ss.android.ugc.aweme.live.plugin.live.LivePluginLoadHelper$start$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Map<String, String> map) {
                        Map<String, String> it = map;
                        Intrinsics.checkNotNullParameter(it, "it");
                        it.put("status", "0");
                        return Unit.INSTANCE;
                    }
                });
                if (LiveOuterService.LLLLLLIL().isLiveAvailable()) {
                    EventBusWrapper.unregister(c0b0l);
                    c0b0l.LIZLLL.LIZ.postValue(C280900Asv.LIZ);
                    c0b0l.LIZ(new ALambdaS890S0100000_6(c0b0l, 695));
                } else {
                    C917630ZsU c917630ZsU = C917630ZsU.LIZ;
                    C917630ZsU.LIZIZ();
                    C280970At2 c280970At2 = c0b0l.LIZLLL;
                    AbstractC280870Ass value = c280970At2.LIZ.getValue();
                    C280900Asv c280900Asv = C280900Asv.LIZ;
                    if (!Intrinsics.areEqual(value, c280900Asv)) {
                        c280970At2.LIZJ.postValue(Boolean.TRUE);
                        c280970At2.LIZ.postValue(new C280880Ast(0));
                    }
                    int i = C917630ZsU.LIZJ;
                    if (1 <= i && i < 101) {
                        C280970At2 c280970At22 = c0b0l.LIZLLL;
                        if (!Intrinsics.areEqual(c280970At22.LIZ.getValue(), c280900Asv)) {
                            c280970At22.LIZ.postValue(new C280880Ast(i));
                        }
                    }
                }
                EventBusWrapper.register(c0b0l);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.plu.l.SimpleLiveActivity", "com_ss_android_ugc_aweme_live_plugin_live_SimpleLiveActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            try {
                C280950At0.LIZ.LIZIZ(new C0BEE());
                finish();
                C1EWD.LIZJ(6, "SimpleLiveActivity_", e.getMessage());
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.plu.l.SimpleLiveActivity", "com_ss_android_ugc_aweme_live_plugin_live_SimpleLiveActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SimpleLiveActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
