package com.bytedance.ies.outertest.cn;

import X.AbstractC819690Vyu;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C19769412Gj;
import X.C19769512Gk;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes13.dex */
public final class OuterTestGuideDialogActivity extends AppCompatActivity {
    public static final /* synthetic */ KProperty[] c;
    public AbstractC819690Vyu a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new Function0<Method>() { // from class: com.bytedance.ies.outertest.cn.OuterTestGuideDialogActivity$method$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Method invoke() throws NoSuchMethodException, SecurityException {
            try {
                Class<? super Object> superclass = this.this$0.getWindow().getClass().getSuperclass();
                if (superclass != null) {
                    Method method = superclass.getDeclaredMethod("shouldCloseOnTouch", Context.class, MotionEvent.class);
                    Intrinsics.checkExpressionValueIsNotNull(method, "method");
                    method.setAccessible(true);
                    return method;
                }
                throw new TypeCastException("null cannot be cast to non-null type java.lang.Class<in android.view.Window>");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.out.cn.OuterTestGuideDialogActivity$method$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
    });

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(OuterTestGuideDialogActivity.class), "method", "getMethod()Ljava/lang/reflect/Method;");
        Reflection.property1(propertyReference1Impl);
        c = new KProperty[]{propertyReference1Impl};
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        AbstractC819690Vyu abstractC819690Vyu = this.a;
        if (abstractC819690Vyu != null) {
            abstractC819690Vyu.LIZIZ();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.out.cn.OuterTestGuideDialogActivity", "com_bytedance_ies_outertest_cn_OuterTestGuideDialogActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.out.cn.OuterTestGuideDialogActivity", "com_bytedance_ies_outertest_cn_OuterTestGuideDialogActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Lazy lazy = this.b;
        KProperty[] kPropertyArr = c;
        Method method = (Method) lazy.getValue();
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
        if (method != null) {
            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, getWindow(), new Object[]{this, motionEvent});
        }
        if ((objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Boolean) && objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null && Intrinsics.areEqual(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, Boolean.TRUE)) {
            AbstractC819690Vyu abstractC819690Vyu = this.a;
            if (abstractC819690Vyu != null) {
                abstractC819690Vyu.LIZJ();
            }
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        AbstractC819690Vyu updateDialogScene;
        String name = OuterTestGuideDialogActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        setFinishOnTouchOutside(true);
        if (C19769512Gk.LIZ() == null) {
            finish();
            return;
        }
        int intExtra = getIntent().getIntExtra("ENTER_FROM", 0);
        if (intExtra != 0) {
            if (intExtra != 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Estimate dialog with unknown flag ");
                sb.append(intExtra);
                updateDialogScene = null;
                C19769412Gj.LIZJ(StringBuilderCache.release(sb), null);
            } else {
                updateDialogScene = new GuideDialogScene(this);
            }
        } else {
            updateDialogScene = new UpdateDialogScene(this);
        }
        this.a = updateDialogScene;
        if (updateDialogScene != null) {
            updateDialogScene.LIZ();
        } else {
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), OuterTestGuideDialogActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
