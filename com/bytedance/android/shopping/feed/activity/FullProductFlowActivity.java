package com.bytedance.android.shopping.feed.activity;

import X.C0DBH;
import X.C0E5M;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C338370D8e;
import X.C338390D8g;
import X.C338570D8y;
import X.InterfaceC338530D8u;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.repository.dto.InnerFlowPageStyleDTO;
import com.bytedance.android.shopping.api.IVideoPlayController;
import com.bytedance.android.shopping.api.IVideoZoomController;
import com.bytedance.android.shopping.feed.SearchDataCenter;
import com.bytedance.android.shopping.feed.fragment.VideoProductFeedFragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS891S0100000_7;

/* loaded from: classes53.dex */
public final class FullProductFlowActivity extends AbsActivity {
    public static final Map<String, C338370D8e> c = new LinkedHashMap();
    public Function2<? super String, ? super Float, Unit> a;
    public Function1<? super String, Unit> b;

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        c.remove(getIntent().getStringExtra("video_product_delegate_id"));
        Function2<? super String, ? super Float, Unit> function2 = this.a;
        if (function2 != null) {
            C338390D8g.LIZ.removeFractionListener(function2, null, this.b);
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

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.f.act.FullProductFlowActivity", "com_bytedance_android_shopping_feed_activity_FullProductFlowActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.f.act.FullProductFlowActivity", "com_bytedance_android_shopping_feed_activity_FullProductFlowActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        AnchorV3Param anchorV3Param;
        String name = FullProductFlowActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0d75);
        overridePendingTransition(0, 0);
        C338370D8e c338370D8e = (C338370D8e) ((LinkedHashMap) c).get(getIntent().getStringExtra("video_product_delegate_id"));
        if (c338370D8e != null && (anchorV3Param = c338370D8e.LIZ) != null) {
            C338570D8y c338570D8y = VideoProductFeedFragment.Companion;
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            InnerFlowPageStyleDTO innerFlowPageStyleDTO = c338370D8e.LIZIZ;
            if (innerFlowPageStyleDTO == null) {
                innerFlowPageStyleDTO = new InnerFlowPageStyleDTO();
            }
            IVideoZoomController iVideoZoomController = c338370D8e.LIZJ;
            IVideoPlayController iVideoPlayController = c338370D8e.LIZLLL;
            C0DBH c0dbh = c338370D8e.LJ;
            SearchDataCenter searchDataCenter = c338370D8e.LJFF;
            c338570D8y.getClass();
            C338570D8y.LIZ(this, supportFragmentManager, anchorV3Param, innerFlowPageStyleDTO, iVideoZoomController, iVideoPlayController, c0dbh, searchDataCenter);
            InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(anchorV3Param.getNewMonitorName());
            if (interfaceC338530D8u != null) {
                interfaceC338530D8u.LIZ("render_start");
            }
        }
        this.a = (AnonymousClass2) new Function2<String, Float, Unit>() { // from class: com.bytedance.android.shopping.feed.activity.FullProductFlowActivity.onCreate.2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, Float f) {
                f.floatValue();
                return Unit.INSTANCE;
            }
        };
        ALambdaS891S0100000_7 aLambdaS891S0100000_7 = new ALambdaS891S0100000_7(this, 298);
        this.b = aLambdaS891S0100000_7;
        Function2<? super String, ? super Float, Unit> function2 = this.a;
        if (function2 != null) {
            C338390D8g.LIZ.addFractionListener(function2, null, aLambdaS891S0100000_7);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), FullProductFlowActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
