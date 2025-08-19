package com.bytedance.locallife.activity;

import X.C1229010hyi;
import X.C506970Jng;
import X.C830980Wc1;
import X.InterfaceC1228990hyg;
import X.InterfaceC2383571ICi;
import android.app.Activity;
import android.app.ActivityOptions;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes20.dex */
public abstract class AwemeDefaultDitoActivity extends AmeSSActivity implements InterfaceC2383571ICi {
    public InterfaceC1228990hyg b;
    public WeakReference<Activity> c;
    public boolean a = true;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 13));
    public final long e = 200;

    @Override // X.InterfaceC2383571ICi
    public final AwemeDefaultDitoActivity L1() {
        return this;
    }

    @Override // X.InterfaceC2383571ICi
    public abstract void M0();

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        InterfaceC1228990hyg interfaceC1228990hyg = this.b;
        if (interfaceC1228990hyg != null && interfaceC1228990hyg.onBackPressed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        X3(this, true, 2);
        super.onPause();
    }

    @Override // X.InterfaceC2383571ICi
    public final void LLIIIZ() {
        this.a = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).setAlpha(1.0f);
        this.b = null;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.act.AwemeDefaultDitoActivity", "com_bytedance_locallife_activity_AwemeDefaultDitoActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC2383571ICi
    public final void l2(InterfaceC1228990hyg interfaceC1228990hyg) {
        this.b = interfaceC1228990hyg;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (!this.a) {
            InterfaceC1228990hyg interfaceC1228990hyg = this.b;
            if (interfaceC1228990hyg != null && interfaceC1228990hyg.dispatchTouchEvent(ev)) {
                finish();
                return true;
            }
            return true;
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (((Boolean) this.d.getValue()).booleanValue()) {
            this.a = false;
            EventBus.getDefault().post(new C1229010hyi(new WeakReference(this)));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).setAlpha(0.0f);
            try {
                Method declaredMethod = Activity.class.getDeclaredMethod("getActivityOptions", new Class[0]);
                declaredMethod.setAccessible(true);
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, this, new Object[0]);
                Class<?> cls = null;
                for (Class<?> cls2 : Activity.class.getDeclaredClasses()) {
                    if (cls2.getSimpleName().contains("TranslucentConversionListener")) {
                        cls = cls2;
                    }
                }
                final WeakReference weakReference = new WeakReference(null);
                Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(Activity.class.getClassLoader(), new Class[]{cls}, new InvocationHandler(weakReference) { // from class: X.01vb
                    public final WeakReference<InterfaceC532501vc> a;

                    {
                        this.a = weakReference;
                    }

                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj, Method method, Object[] objArr) {
                        try {
                            if (((Boolean) objArr[0]).booleanValue() && this.a.get() != null) {
                                this.a.get().LIZ();
                            } else if (this.a.get() != null) {
                                this.a.get().LIZIZ();
                            }
                            return null;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.lo.dit.com.ut.TranslucentUtils$MyInvocationHandler", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            if (this.a.get() != null) {
                                this.a.get().LIZIZ();
                                return null;
                            }
                            return null;
                        }
                    }
                });
                Method declaredMethod2 = Activity.class.getDeclaredMethod("convertToTranslucent", cls, ActivityOptions.class);
                declaredMethod2.setAccessible(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod2, this, new Object[]{objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke});
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.dit.com.ut.TranslucentUtils", "con1acttra10afl", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        super.onCreate(bundle);
    }

    @Override // X.InterfaceC2383571ICi
    public final void LLLJ(DitoFragment oldFra, DitoFragment newFra) {
        Intrinsics.checkNotNullParameter(oldFra, "oldFra");
        Intrinsics.checkNotNullParameter(newFra, "newFra");
        FragmentActivity activity = oldFra.getActivity();
        if (activity != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).setVisibility(4);
            this.c = new WeakReference<>(activity);
        }
        newFra.PV().LJJLIIIJJI().observe(this, new C506970Jng(new ALambdaS910S0100000_26(this, 8)));
    }

    public static void X3(AwemeDefaultDitoActivity awemeDefaultDitoActivity, boolean z, int i) {
        long j;
        Activity activity;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            j = awemeDefaultDitoActivity.e;
        } else {
            j = 0;
        }
        WeakReference<Activity> weakReference = awemeDefaultDitoActivity.c;
        if (weakReference != null && (activity = weakReference.get()) != null) {
            ALambdaS551S0200000_26 aLambdaS551S0200000_26 = new ALambdaS551S0200000_26(activity, awemeDefaultDitoActivity, 0);
            if (z) {
                aLambdaS551S0200000_26.invoke();
            } else {
                C830980Wc1.LIZIZ(j, new ALambdaS857S0100000_26(aLambdaS551S0200000_26, 12));
            }
        }
    }
}
