package com.ss.android.ugc.aweme.tools.infini.selectframe;

import X.AbstractActivityC706820RhF;
import X.AbstractC2274651Dts;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2273661DsH;
import X.C2274291DtI;
import X.C678010Qbs;
import X.C706770RhA;
import X.C718120RzT;
import X.C764620TsH;
import X.InterfaceC709770Rm0;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.selectframe.InfiniSelectFrameEditParams;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.payment.NLEPlayerService;
import com.ss.android.ugc.aweme.tools.infini.selectframe.InfiniSelectFrameActivity;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniSelectFrameActivity extends AbstractActivityC706820RhF {
    public static final /* synthetic */ int o = 0;
    public final C718120RzT j;
    public C678010Qbs k;
    public Long l;

    /* renamed from: m, reason: collision with root package name */
    public final C764620TsH f13456m;
    public final Lazy n;

    @Override // X.AbstractActivityC706820RhF
    public final void l4(boolean z, boolean z2) {
    }

    @Override // X.AbstractActivityC706820RhF
    public final void n4() {
    }

    @Override // X.AbstractActivityC706820RhF
    public final int k4() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060566);
    }

    public final InfiniSelectFrameEditParams v4() {
        return (InfiniSelectFrameEditParams) this.n.getValue();
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        CreativeMonitorExperiment.LJII("leave_select_frame_page", new ALambdaS902S0100000_18(this, 744));
        super.onDestroy();
        this.j.getClass();
        C718120RzT.LIZ(this);
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // X.AbstractActivityC706820RhF, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public InfiniSelectFrameActivity() {
        NLEPlayerService.LIZ.getClass();
        NLEPlayerService.Companion.LIZIZ.getValue().LIZIZ();
        this.j = new C718120RzT(new ALambdaS849S0100000_18(this, 752));
        this.f13456m = new C764620TsH();
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 751));
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.selectframe.InfiniSelectFrameActivity", "com_ss_android_ugc_aweme_tools_infini_selectframe_InfiniSelectFrameActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.inf.selectframe.InfiniSelectFrameActivity", "com_ss_android_ugc_aweme_tools_infini_selectframe_InfiniSelectFrameActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        this.j.LJ(this, outState);
        C678010Qbs c678010Qbs = this.k;
        if (c678010Qbs != null) {
            c678010Qbs.onSaveInstanceState(outState);
        }
    }

    @Override // X.AbstractActivityC706820RhF
    public final void q4(boolean z) {
        if (z) {
            View viewFindViewById = findViewById(R.id.container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            ViewExKt.LJFF(C706770RhA.LJIILIIL(this), viewFindViewById);
        }
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Parcelable creationData;
        ExportedComposeEntry.onExportedActivityInlet(this);
        String name = InfiniSelectFrameActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        this.j.LIZLLL(this, bundle);
        super.onCreate(bundle);
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setId(R.id.container);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.tools.infini.selectframe.InfiniSelectFrameActivity.onCreateActivity()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, frameLayout);
        CreativeMonitorExperiment.LJII("enter_select_frame_page", new ALambdaS902S0100000_18(this, 743));
        this.l = Long.valueOf(System.currentTimeMillis());
        InfiniSelectFrameEditParams infiniSelectFrameEditParamsV4 = v4();
        if ((bundle == null || (creationData = bundle.getParcelable("creation_data")) == null) && (creationData = v4().a) == null) {
            creationData = new CreationData();
        }
        CreationData creationData2 = (CreationData) creationData;
        infiniSelectFrameEditParamsV4.getClass();
        Intrinsics.checkNotNullParameter(creationData2, "<set-?>");
        infiniSelectFrameEditParamsV4.a = creationData2;
        C2274291DtI.LIZ(this, new ALambdaS902S0100000_18(this, 745));
        AlsDSLKt.LIZ(this, AFLambdaS375S0000000_18.get$arr$(271));
        final ObjectContainer objectContainerLJFF = AlsDSLKt.LIZJ(this).LJFF();
        if (objectContainerLJFF != null) {
            C2273661DsH c2273661DsH = new C2273661DsH(this, AbstractC2274651Dts.class);
            c2273661DsH.LJ = new InterfaceC709770Rm0() { // from class: X.0TsG
                @Override // X.InterfaceC709770Rm0
                public final Scene LIZ(ClassLoader classLoader, String str, Bundle bundle2) {
                    Intrinsics.checkNotNullParameter(classLoader, "<unused var>");
                    Intrinsics.checkNotNullParameter(str, "<unused var>");
                    InfiniSelectFrameActivity infiniSelectFrameActivity = this.LIZ;
                    ObjectContainer oc = objectContainerLJFF;
                    InfiniSelectFrameEditParams params = infiniSelectFrameActivity.v4();
                    Intrinsics.checkNotNullParameter(oc, "oc");
                    Intrinsics.checkNotNullParameter(params, "params");
                    C678010Qbs c678010Qbs = new C678010Qbs(oc);
                    this.LIZ.k = c678010Qbs;
                    return c678010Qbs;
                }
            };
            c2273661DsH.LIZJ = R.id.container;
            c2273661DsH.LIZLLL = false;
            c2273661DsH.LIZ();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), InfiniSelectFrameActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
