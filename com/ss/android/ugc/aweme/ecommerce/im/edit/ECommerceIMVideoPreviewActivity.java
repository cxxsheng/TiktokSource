package com.ss.android.ugc.aweme.ecommerce.im.edit;

import X.AbstractActivityC706820RhF;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C706720Rh5;
import X.C706770RhA;
import X.InterfaceC431250Goq;
import X.InterfaceC679930Qey;
import X.InterfaceC716520Rwt;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.KeyEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ECommerceIMVideoPreviewActivity extends AbstractActivityC706820RhF {
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC679930Qey f9657m;
    public InterfaceC716520Rwt n;
    public InterfaceC431250Goq o;
    public SurfaceView p;
    public C706720Rh5 q;
    public boolean r;
    public DuxCheckBox s;
    public Map<Integer, View> j = new LinkedHashMap();

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9658t = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 261));

    @Override // com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // X.AbstractActivityC706820RhF
    public final void n4() {
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        SurfaceView surfaceView = this.p;
        if (surfaceView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSurfaceView");
            surfaceView = null;
        }
        aVScreenAdaptPresenter.LIZJ(this.k, this.l, surfaceView);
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

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.eco1.i.edi.ECommerceIMVideoPreviewActivity", "com_ss_android_ugc_aweme_ecommerce_im_edit_ECommerceIMVideoPreviewActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.eco1.i.edi.ECommerceIMVideoPreviewActivity", "com_ss_android_ugc_aweme_ecommerce_im_edit_ECommerceIMVideoPreviewActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(final Context newBase) {
        boolean zPush = SceneContextTracker.push(this, "attachBaseContext", "activity");
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(new ContextWrapper(newBase) { // from class: X.0Rgo
            @Override // android.content.ContextWrapper, android.content.Context
            public final Object getSystemService(String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                if (Intrinsics.areEqual("audio", name)) {
                    return getApplicationContext().getSystemService(name);
                }
                return super.getSystemService(name);
            }
        });
        SceneContextTracker.pop(zPush);
    }

    @Override // X.AbstractActivityC706820RhF
    public final void q4(boolean z) {
        int iLJIILIIL = C706770RhA.LJIILIIL(this);
        View viewFindViewById = findViewById(R.id.e8__res_0x7f0a25f6);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        if (!z) {
            iLJIILIIL = 0;
        }
        layoutParams2.topMargin = iLJIILIIL;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams2);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.j == null) {
            this.j = new LinkedHashMap();
        }
        View viewFindViewById = this.j.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.j.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x01ab  */
    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r20) {
        /*
            Method dump skipped, instructions count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ecommerce.im.edit.ECommerceIMVideoPreviewActivity.onCreate(android.os.Bundle):void");
    }

    @Override // X.AbstractActivityC706820RhF
    public final void l4(boolean z, boolean z2) {
        int iLJIILJJIL = AVScreenAdaptPresenter.LIZ.LJIILJJIL(null);
        View viewFindViewById = findViewById(R.id.e8__res_0x7f0a25f5);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        if (!z) {
            iLJIILJJIL = 0;
        }
        layoutParams2.bottomMargin = iLJIILJJIL;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams2);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent event) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ECommerceIMVideoPreviewActivity.class.getName(), null);
        }
        Intrinsics.checkNotNullParameter(event, "event");
        if (i == 4) {
            setResult(0);
            finish();
            return false;
        }
        return super.onKeyDown(i, event);
    }
}
