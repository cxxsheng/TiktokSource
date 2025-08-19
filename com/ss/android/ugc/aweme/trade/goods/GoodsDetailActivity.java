package com.ss.android.ugc.aweme.trade.goods;

import X.C1008860cFd;
import X.C1015870cQw;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1511830pKs;
import X.C1511840pKt;
import X.C15ON;
import X.C16GN;
import X.C16OP;
import X.C16PJ;
import X.C16RH;
import X.C20802816Lv;
import X.C3120012t;
import X.C865703Js;
import X.InterfaceC1916600zrj;
import X.InterfaceC20802716Lu;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.poi.service.IPoiDebugService;
import com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public final class GoodsDetailActivity extends AmeSSActivity implements InterfaceC20802716Lu {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 595));
    public ActivityResultListener b;

    @Override // X.InterfaceC20802716Lu
    public final void LLIL() {
        finish();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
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

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        ActivityResultCaller activityResultCallerFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailPage");
        if ((activityResultCallerFindFragmentByTag instanceof C16RH) && ((C16RH) activityResultCallerFindFragmentByTag).mc()) {
            return;
        }
        super.onBackPressed();
        ((C20802816Lv) this.a.getValue()).g.setValue(new C15ON("others", "full", -1));
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tra16.goo.GoodsDetailActivity", "com_ss_android_ugc_aweme_trade_goods_GoodsDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.tra16.goo.GoodsDetailActivity", "com_ss_android_ugc_aweme_trade_goods_GoodsDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.activity.IActivityResult
    public final void setActivityResultListener(ActivityResultListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b = listener;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Uri data;
        Uri data2;
        String queryParameter;
        String stringExtra;
        Uri data3;
        String stringExtra2;
        String queryParameter2;
        String stringExtra3;
        Uri data4;
        Uri data5;
        Uri data6;
        Bundle extras;
        String string;
        Uri data7;
        String name = GoodsDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        C16OP c16op = C16OP.LIZ;
        Intent intent = getIntent();
        String stringExtra4 = null;
        if (intent != null) {
            data = intent.getData();
        } else {
            data = null;
        }
        InterfaceC1916600zrj interfaceC1916600zrjL3 = c16op.LIZ(C16GN.LIZIZ(data)).L3();
        Intent intent2 = getIntent();
        if (intent2 != null) {
            data2 = intent2.getData();
        } else {
            data2 = null;
        }
        if (interfaceC1916600zrjL3.LIZ(this, data2)) {
            finish();
            return;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        IPoiDebugService iPoiDebugService = (IPoiDebugService) ServiceManager.get().getService(IPoiDebugService.class);
        if (iPoiDebugService != null) {
            Intent intent3 = getIntent();
            if (intent3 != null) {
                data7 = intent3.getData();
            } else {
                data7 = null;
            }
            iPoiDebugService.checkBizCodeInvalid(C16GN.LIZIZ(data7), new ALambdaS888S0100000_4(booleanRef, 779));
        }
        if (booleanRef.element) {
            ToastUtils.INSTANCE.showToast(this, "跳转商详的schema中biz_code不合法, 请联系张孝宗处理该问题", 1);
            finish();
            return;
        }
        String str = "unknown";
        if (C16PJ.LIZIZ()) {
            C1015870cQw.LJI(this, "a2552.b9338");
            if (C3120012t.LIZ) {
                Intent intent4 = getIntent();
                if (intent4 != null && (extras = intent4.getExtras()) != null && (string = extras.getString("biz_code")) != null) {
                    str = string;
                }
                C1015870cQw.LJII(this, str);
            }
        } else {
            Intent intent5 = getIntent();
            if (intent5 != null && (data5 = intent5.getData()) != null) {
                queryParameter = data5.getQueryParameter("source_btm_token");
            } else {
                queryParameter = null;
            }
            Intent intent6 = getIntent();
            if (intent6 != null) {
                stringExtra = intent6.getStringExtra("source_btm_token");
            } else {
                stringExtra = null;
            }
            if (queryParameter == null || StringsKt__StringsKt.isBlank(queryParameter)) {
                queryParameter = stringExtra;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Intent intent7 = getIntent();
            if (intent7 != null) {
                data3 = intent7.getData();
            } else {
                data3 = null;
            }
            String strLIZIZ = C16GN.LIZIZ(data3);
            Intent intent8 = getIntent();
            if (intent8 != null) {
                stringExtra2 = intent8.getStringExtra("biz_code");
            } else {
                stringExtra2 = null;
            }
            if ((strLIZIZ == null || StringsKt__StringsKt.isBlank(strLIZIZ)) && (strLIZIZ = stringExtra2) == null) {
                strLIZIZ = "unknown";
            }
            linkedHashMap.put("biz_code", strLIZIZ);
            Intent intent9 = getIntent();
            if (intent9 != null && (data4 = intent9.getData()) != null) {
                queryParameter2 = data4.getQueryParameter("activity_id");
            } else {
                queryParameter2 = null;
            }
            Intent intent10 = getIntent();
            if (intent10 != null) {
                stringExtra3 = intent10.getStringExtra("activity_id");
            } else {
                stringExtra3 = null;
            }
            if ((queryParameter2 != null && !StringsKt__StringsKt.isBlank(queryParameter2)) || (queryParameter2 = stringExtra3) != null) {
                str = queryParameter2;
            }
            linkedHashMap.put("life_product_id", str);
            C1008860cFd.LJIILJJIL("a2552.b9338", queryParameter, this, linkedHashMap);
        }
        FrameLayout frameLayout = new FrameLayout(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setId(R.id.t2k);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.trade.goods.GoodsDetailActivity.com_ss_android_ugc_aweme_trade_goods_GoodsDetailActivity__onCreate$___twin___()");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, frameLayout);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.autoDarkModeEnable(false);
        immersionBarWith.statusBarColor(R.color.BGReverse);
        immersionBarWith.statusBarDarkFont(true);
        immersionBarWith.fitsSystemWindows(true);
        immersionBarWith.init();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager.findFragmentByTag("com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailPage") == null) {
            Intent intent11 = getIntent();
            long longExtra = 0;
            if (intent11 != null) {
                longExtra = intent11.getLongExtra("launch_timestamps", 0L);
            }
            Intent intent12 = getIntent();
            if (intent12 != null) {
                data6 = intent12.getData();
            } else {
                data6 = null;
            }
            Intent intent13 = getIntent();
            if (intent13 != null) {
                stringExtra4 = intent13.getStringExtra("dito_trace_session_id");
            }
            GoodsDetailBizContainerFragment goodsDetailBizContainerFragmentLIZ = C1511840pKt.LIZ(new C1511830pKs(longExtra, true, false, data6, null, null, this, stringExtra4, 304));
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(frameLayout.getId(), goodsDetailBizContainerFragmentLIZ, "com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailPage");
            fragmentTransactionBeginTransaction.commit();
        }
        ((C20802816Lv) this.a.getValue()).a.observe(this, new C865703Js(new ALambdaS926S0100000_42(this, 501)));
        ((C20802816Lv) this.a.getValue()).b = getIntent().getData();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), GoodsDetailActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("GoodsDetailActivity");
        }
        super.onActivityResult(i, i2, intent);
        ActivityResultListener activityResultListener = this.b;
        if (activityResultListener != null) {
            activityResultListener.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }
}
