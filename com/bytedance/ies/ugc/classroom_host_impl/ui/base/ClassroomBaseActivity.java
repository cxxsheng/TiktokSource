package com.bytedance.ies.ugc.classroom_host_impl.ui.base;

import X.C0XE4;
import X.C1E8I;
import X.C2280261E6z;
import X.C2320431FlW;
import X.C818240VwZ;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.classroom.classroom_base.performance.ClassroomPageMonitorEvent;
import com.bytedance.classroom.service_api.api.IClassroomOuterService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.ugc.classroom_host_impl.ClassroomHostServiceImpl;
import com.bytedance.ies.ugc.classroom_host_impl.ui.base.ClassroomBaseActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;

/* loaded from: classes46.dex */
public abstract class ClassroomBaseActivity extends C0XE4 implements C1E8I {
    public final int a = 1;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS880S0100000_49(this, 97));

    @Override // X.C1E8I
    public final void LJIIL() {
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity
    public final boolean enableAudioFocusIntercept() {
        return false;
    }

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d068f;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public final boolean useNewActivityInOutAnimation() {
        return true;
    }

    public int Y3() {
        return this.a;
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.cla3.ui.ba.cla23", "com_bytedance_ies_ugc_classroom_host_impl_ui_base_ClassroomBaseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Z3(int i) {
        ClassroomPageMonitorEvent pageMonitorEvent = ClassroomPageMonitorEvent.Companion.getPageMonitorEvent(this);
        pageMonitorEvent.markUIEnd();
        pageMonitorEvent.getClass();
        if (!Intrinsics.areEqual(pageMonitorEvent, ClassroomPageMonitorEvent.LJJIIJ)) {
            pageMonitorEvent.LJIIZILJ = i;
        }
        pageMonitorEvent.markAllEnd();
        pageMonitorEvent.reportEvent(this, AFLambdaS377S0000000_19.get$arr$(112));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context newBase) {
        boolean zPush = SceneContextTracker.push(this, "attachBaseContext", "activity");
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        C2280261E6z c2280261E6z = (C2280261E6z) this.b.getValue();
        c2280261E6z.getClass();
        if ((c2280261E6z.LIZIZ & 48) == 16) {
            c2280261E6z.LIZ.getDelegate().setLocalNightMode(1);
        } else {
            c2280261E6z.LIZ.getDelegate().setLocalNightMode(2);
        }
        C2280261E6z c2280261E6z2 = (C2280261E6z) this.b.getValue();
        c2280261E6z2.getClass();
        Configuration configuration = new Configuration(newBase.getResources().getConfiguration());
        configuration.mcc = ((Number) c2280261E6z2.LIZJ.getValue()).intValue();
        configuration.uiMode = (c2280261E6z2.LIZIZ & 48) | (configuration.uiMode & (-49));
        Context contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(newBase, configuration);
        Intrinsics.checkNotNullExpressionValue(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext, "createConfigurationContext(...)");
        super.attachBaseContext(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext);
        C2280261E6z c2280261E6z3 = (C2280261E6z) this.b.getValue();
        c2280261E6z3.getClass();
        Resources resources = c2280261E6z3.LIZ.getBaseContext().getResources();
        Configuration configuration2 = c2280261E6z3.LIZ.getBaseContext().getResources().getConfiguration();
        if (configuration2 != null) {
            configuration2.mcc = newBase.getResources().getConfiguration().mcc;
        } else {
            configuration2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(resources, configuration2, c2280261E6z3.LIZ.getBaseContext().getResources().getDisplayMetrics());
        SceneContextTracker.pop(zPush);
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException {
        Uri data;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        ClassroomPageMonitorEvent.Companion.getClass();
        Map<String, ClassroomPageMonitorEvent> map = ClassroomPageMonitorEvent.LJJIII;
        ClassroomPageMonitorEvent classroomPageMonitorEvent = (ClassroomPageMonitorEvent) ((LinkedHashMap) map).get(ClassroomPageMonitorEvent.Companion.LIZ(this));
        if (classroomPageMonitorEvent == null) {
            classroomPageMonitorEvent = new ClassroomPageMonitorEvent();
            map.put(ClassroomPageMonitorEvent.Companion.LIZ(this), classroomPageMonitorEvent);
        }
        if (!Intrinsics.areEqual(classroomPageMonitorEvent, ClassroomPageMonitorEvent.LJJIIJ)) {
            classroomPageMonitorEvent.LIZ = System.currentTimeMillis();
        }
        Intent intent = getIntent();
        if (intent != null) {
            data = intent.getData();
        } else {
            data = null;
        }
        final C818240VwZ c818240VwZ = new C818240VwZ(data);
        if (!c818240VwZ.LIZJ && !c818240VwZ.LIZLLL) {
            c818240VwZ.LIZJ = true;
            c818240VwZ.LIZLLL = false;
            c818240VwZ.LJI = System.currentTimeMillis();
        }
        if (bundle != null) {
            bundle.remove("android:fragments");
            bundle.remove("android:support:fragments");
            Bundle bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
            if (bundle2 != null) {
                bundle2.remove("android:support:fragments");
            }
            c818240VwZ.LJIIIZ = 1;
        }
        super.onCreate(bundle);
        Hive.INSTANCE.getClass();
        if (Hive.LIZJ("com.ss.android.ugc.aweme.classroom")) {
            X3((IClassroomOuterService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IClassroomOuterService.class)), c818240VwZ);
            return;
        }
        IPluginService iPluginService = (IPluginService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IPluginService.class));
        if (iPluginService == null) {
            return;
        }
        if (!iPluginService.checkPluginInstalled("com.ss.android.ugc.aweme.classroom")) {
            C2320431FlW c2320431FlWLIZIZ = ServiceManagerExt.loadService(Reflection.getOrCreateKotlinClass(IClassroomOuterService.class)).LIZIZ(true);
            c2320431FlWLIZIZ.addOnSuccess(new ServiceLoadSuccessCallback() { // from class: X.1E6y
                @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
                public final void onSuccess(Object obj, String str) {
                    final IClassroomOuterService iClassroomOuterService = (IClassroomOuterService) obj;
                    final ClassroomBaseActivity classroomBaseActivity = this.LIZ;
                    final C818240VwZ c818240VwZ2 = c818240VwZ;
                    ThreadUtils.LIZIZ(new Runnable() { // from class: X.1E70
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            classroomBaseActivity.X3(iClassroomOuterService, c818240VwZ2);
                        }
                    });
                }
            });
            c2320431FlWLIZIZ.requireByUser("classroom");
        } else {
            if (iPluginService.checkPluginLoaded("com.ss.android.ugc.aweme.classroom")) {
                return;
            }
            if (iPluginService.load("com.ss.android.ugc.aweme.classroom")) {
                X3((IClassroomOuterService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IClassroomOuterService.class)), c818240VwZ);
            } else {
                finish();
            }
        }
    }

    public final void X3(IClassroomOuterService iClassroomOuterService, C818240VwZ c818240VwZ) throws JSONException {
        ClassroomPageMonitorEvent pageMonitorEvent = ClassroomPageMonitorEvent.Companion.getPageMonitorEvent(this);
        pageMonitorEvent.getClass();
        ClassroomPageMonitorEvent classroomPageMonitorEvent = ClassroomPageMonitorEvent.LJJIIJ;
        if (!Intrinsics.areEqual(pageMonitorEvent, classroomPageMonitorEvent)) {
            pageMonitorEvent.LJIIIZ = System.currentTimeMillis() - pageMonitorEvent.LIZ;
        }
        if (!Intrinsics.areEqual(pageMonitorEvent, classroomPageMonitorEvent)) {
            pageMonitorEvent.LJI = System.currentTimeMillis();
        }
        String str = "";
        if (iClassroomOuterService == null) {
            PageCreateStatus status = PageCreateStatus.OUTER_SERVICE_LOSS;
            c818240VwZ.getClass();
            Intrinsics.checkNotNullParameter(status, "status");
            c818240VwZ.LJ = status;
            c818240VwZ.LJFF = "";
            c818240VwZ.LIZ();
            Z3(-2001);
            finish();
            return;
        }
        if (!iClassroomOuterService.isInitialized()) {
            c818240VwZ.LJIIJ = 1;
            iClassroomOuterService.init(new ClassroomHostServiceImpl());
            iClassroomOuterService.registerLynxGlobalEventListener(getApplication());
        }
        if (!iClassroomOuterService.isInitialized()) {
            PageCreateStatus status2 = PageCreateStatus.ACTIVE_INITIAL_FAILED;
            c818240VwZ.getClass();
            Intrinsics.checkNotNullParameter(status2, "status");
            c818240VwZ.LJ = status2;
            c818240VwZ.LJFF = "";
            c818240VwZ.LIZ();
            Z3(-2002);
            finish();
            return;
        }
        Fragment fragmentResolveFragment = iClassroomOuterService.resolveFragment(getIntent(), Y3());
        if (fragmentResolveFragment == null) {
            PageCreateStatus status3 = PageCreateStatus.CONTAINER_FRAGMENT_LOSS;
            c818240VwZ.getClass();
            Intrinsics.checkNotNullParameter(status3, "status");
            c818240VwZ.LJ = status3;
            c818240VwZ.LJFF = "";
            c818240VwZ.LIZ();
            Z3(-2003);
            finish();
            return;
        }
        try {
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.lv6, fragmentResolveFragment);
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            c818240VwZ.LIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.cla3.ui.ba.cla23", "exepagc", "java/lang/Throwable", ProfileManager.VERSION);
            Z3(-2004);
            PageCreateStatus status4 = PageCreateStatus.CONTAINER_FRAGMENT_THROWABLE;
            String message = th.getMessage();
            if (message != null) {
                str = message;
            }
            c818240VwZ.getClass();
            Intrinsics.checkNotNullParameter(status4, "status");
            c818240VwZ.LJ = status4;
            c818240VwZ.LJFF = str;
            c818240VwZ.LIZ();
            finish();
        }
    }
}
