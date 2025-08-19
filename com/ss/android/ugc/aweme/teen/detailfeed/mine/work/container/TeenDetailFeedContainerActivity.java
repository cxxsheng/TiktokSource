package com.ss.android.ugc.aweme.teen.detailfeed.mine.work.container;

import X.AbstractC1218360hhX;
import X.C1218400hhb;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1304080jvn;
import X.InterfaceC1304000jvf;
import android.util.SparseArray;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;

/* loaded from: classes20.dex */
public final class TeenDetailFeedContainerActivity extends TeenBaseComponentActivity {
    @Override // com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity
    public final SparseArray<InterfaceC1304000jvf> Y3() {
        SparseArray<InterfaceC1304000jvf> sparseArray = new SparseArray<>();
        final Class<C1304080jvn> cls = C1304080jvn.class;
        ModelExtKt.LIZ(sparseArray, new AbstractC1218360hhX(cls) { // from class: X.0hhW
            public final Class<T> LIZIZ;

            {
                this.LIZIZ = cls;
            }

            /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
            
                if (r3 == null) goto L41;
             */
            @Override // X.AbstractC1218360hhX, X.InterfaceC1304000jvf
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ(com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity r7) {
                /*
                    r6 = this;
                    r6.LIZ = r7
                    if (r7 == 0) goto L91
                    r0 = 2131572212(0x7f0d35f4, float:1.8770129E38)
                    com.GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(r7, r0)
                    android.view.Window r1 = r7.getWindow()
                    r0 = 48
                    r1.setSoftInputMode(r0)
                    com.bytedance.ies.uikit.base.AbsActivity r0 = r6.LIZ
                    r5 = 0
                    r2 = 0
                    if (r0 == 0) goto Laa
                    androidx.fragment.app.FragmentManager r4 = r0.getSupportFragmentManager()
                    if (r4 == 0) goto Laa
                    java.lang.Class<T extends androidx.fragment.app.Fragment> r0 = r6.LIZIZ
                    if (r0 == 0) goto L92
                    java.lang.String r0 = r0.getName()
                L27:
                    if (r0 == 0) goto Laa
                    java.lang.Class r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)
                    boolean r0 = r2 instanceof java.lang.Class
                    if (r0 == 0) goto Laa
                    if (r2 == 0) goto Laa
                    java.lang.String r0 = r2.getSimpleName()
                    androidx.fragment.app.Fragment r3 = r4.findFragmentByTag(r0)
                    if (r3 != 0) goto L56
                    java.util.List r1 = r4.getFragments()
                    java.lang.String r0 = "getFragments(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    java.lang.Object r3 = kotlin.collections.CollectionsKt.getOrNull(r1, r5)
                    androidx.fragment.app.Fragment r3 = (androidx.fragment.app.Fragment) r3
                    if (r3 != 0) goto L56
                    java.lang.Object r3 = r2.newInstance()
                    androidx.fragment.app.Fragment r3 = (androidx.fragment.app.Fragment) r3
                    if (r3 == 0) goto Laa
                L56:
                    com.bytedance.ies.uikit.base.AbsActivity r0 = r6.LIZ
                    if (r0 == 0) goto L66
                    android.content.Intent r0 = r0.getIntent()
                    if (r0 == 0) goto L66
                    android.os.Bundle r0 = r0.getExtras()
                    if (r0 != 0) goto L6b
                L66:
                    android.os.Bundle r0 = new android.os.Bundle
                    r0.<init>()
                L6b:
                    r3.setArguments(r0)
                    r0 = 1
                    r3.setUserVisibleHint(r0)
                    com.bytedance.ies.uikit.base.AbsActivity r0 = r6.LIZ
                    if (r0 == 0) goto L91
                    androidx.fragment.app.FragmentManager r0 = r0.getSupportFragmentManager()
                    if (r0 == 0) goto L91
                    androidx.fragment.app.FragmentTransaction r2 = r0.beginTransaction()
                    java.lang.Class r0 = r3.getClass()
                    java.lang.String r1 = r0.getSimpleName()
                    r0 = 2131365741(0x7f0a0f6d, float:1.8351356E38)
                    r2.replace(r0, r3, r1)
                    r2.commitAllowingStateLoss()
                L91:
                    return
                L92:
                    com.bytedance.ies.uikit.base.AbsActivity r0 = r6.LIZ
                    if (r0 == 0) goto Laa
                    android.content.Intent r0 = r0.getIntent()
                    if (r0 == 0) goto Laa
                    android.os.Bundle r1 = r0.getExtras()
                    if (r1 == 0) goto Laa
                    java.lang.String r0 = "fragment_class_name"
                    java.lang.String r0 = r1.getString(r0, r2)
                    goto L27
                Laa:
                    r7.finish()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1218350hhW.LIZJ(com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity):void");
            }
        });
        ModelExtKt.LIZ(sparseArray, new C1218400hhb());
        return sparseArray;
    }

    @Override // com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.teen.base.activity.TeenBaseComponentActivity, X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.det2.min73.wor19.con.TeenDetailFeedContainerActivity", "com_ss_android_ugc_aweme_teen_detailfeed_mine_work_container_TeenDetailFeedContainerActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.te.det2.min73.wor19.con.TeenDetailFeedContainerActivity", "com_ss_android_ugc_aweme_teen_detailfeed_mine_work_container_TeenDetailFeedContainerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TeenDetailFeedContainerActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
