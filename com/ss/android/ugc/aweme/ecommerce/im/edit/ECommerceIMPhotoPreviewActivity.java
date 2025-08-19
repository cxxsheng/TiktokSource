package com.ss.android.ugc.aweme.ecommerce.im.edit;

import X.AbstractActivityC706820RhF;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C706770RhA;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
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
public final class ECommerceIMPhotoPreviewActivity extends AbstractActivityC706820RhF {
    public static final /* synthetic */ int o = 0;

    /* renamed from: m, reason: collision with root package name */
    public DuxCheckBox f9656m;
    public Map<Integer, View> j = new LinkedHashMap();
    public int k = -1;
    public int l = -1;
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 260));

    @Override // com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        setResult(0);
    }

    @Override // X.AbstractActivityC706820RhF
    public final void n4() {
        if (this.k != -1 && this.l != -1) {
            AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
            aVScreenAdaptPresenter.LJIILLIIL(this.k, this.l, aVScreenAdaptPresenter.LJIILJJIL(null), _$_findCachedViewById(R.id.s___res_0x7f0a7f2a));
        }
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.eco1.i.edi.ECommerceIMPhotoPreviewActivity", "com_ss_android_ugc_aweme_ecommerce_im_edit_ECommerceIMPhotoPreviewActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.eco1.i.edi.ECommerceIMPhotoPreviewActivity", "com_ss_android_ugc_aweme_ecommerce_im_edit_ECommerceIMPhotoPreviewActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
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

    /* JADX WARN: Removed duplicated region for block: B:21:0x00bb  */
    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r6) {
        /*
            r5 = this;
            java.lang.Class<com.ss.android.ugc.aweme.ecommerce.im.edit.ECommerceIMPhotoPreviewActivity> r0 = com.ss.android.ugc.aweme.ecommerce.im.edit.ECommerceIMPhotoPreviewActivity.class
            java.lang.String r2 = r0.getName()
            androidx.fragment.app.FixSpecialEffectControllerSetting r0 = androidx.fragment.app.FixSpecialEffectControllerSetting.INSTANCE
            java.util.List r1 = r0.getActivityList()
            if (r1 == 0) goto L21
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L21
            boolean r0 = r1.contains(r2)
            if (r0 == 0) goto L21
            androidx.fragment.app.FragmentManager r0 = r5.getSupportFragmentManager()
            androidx.fragment.app.IgnoreAttachWindowSpecialEffectController.setController(r0)
        L21:
            super.onCreate(r6)
            android.view.Window r1 = r5.getWindow()
            r0 = 128(0x80, float:1.794E-43)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(r1, r0)
            r0 = 2131558643(0x7f0d00f3, float:1.8742608E38)
            com.GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(r5, r0)
            android.content.Intent r1 = r5.getIntent()
            java.lang.String r0 = "arg.image.path"
            java.lang.String r3 = r1.getStringExtra(r0)
            if (r3 == 0) goto Lc0
            boolean r0 = com.ss.android.ugc.tools.utils.FileUtils.LIZJ(r3)
            if (r0 == 0) goto Lc0
            java.io.File r0 = new java.io.File
            r0.<init>(r3)
            android.net.Uri r0 = android.net.Uri.fromFile(r0)
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = X.C1389750m9y.LIZLLL(r0)
            X.0RZe r0 = new X.0RZe
            r0.<init>()
            r4 = 0
            com.ss.android.ugc.tools.image.AVFrescoHelper.loadBitmapSynchronized(r1, r4, r4, r0)
            r0 = 2131365496(0x7f0a0e78, float:1.8350859E38)
            android.view.View r2 = r5._$_findCachedViewById(r0)
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 1946(0x79a, float:2.727E-42)
            r1.<init>(r5, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            r0 = 2131365293(0x7f0a0dad, float:1.8350447E38)
            android.view.View r2 = r5._$_findCachedViewById(r0)
            Y.ACListenerS29S1100000_2 r1 = new Y.ACListenerS29S1100000_2
            r0 = 18
            r1.<init>(r5, r3, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            r0 = 2131368696(0x7f0a1af8, float:1.835735E38)
            android.view.View r3 = r5.findViewById(r0)
            java.lang.String r0 = "findViewById(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            com.bytedance.dux.widget.DuxCheckBox r3 = (com.bytedance.dux.widget.DuxCheckBox) r3
            r5.f9656m = r3
            if (r3 == 0) goto Lbf
            android.content.Intent r1 = r5.getIntent()
            java.lang.String r0 = "key.save.to.album"
            boolean r0 = r1.getBooleanExtra(r0, r4)
            if (r0 == 0) goto Lbc
            kotlin.Lazy r0 = r5.n
            java.lang.Object r2 = r0.getValue()
            com.ss.android.ugc.aweme.ecommerce.im.edit.preview.ECommerceIMPreviewSavePermissionHelper r2 = (com.ss.android.ugc.aweme.ecommerce.im.edit.preview.ECommerceIMPreviewSavePermissionHelper) r2
            r2.getClass()
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 30
            if (r1 >= r0) goto Lbb
            androidx.fragment.app.FragmentActivity r1 = r2.LIZ
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r0 = 10
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager.LJIIJJI(r0, r1)
            if (r0 == 0) goto Lbc
        Lbb:
            r4 = 1
        Lbc:
            r3.setChecked(r4)
        Lbf:
            return
        Lc0:
            r5.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ecommerce.im.edit.ECommerceIMPhotoPreviewActivity.onCreate(android.os.Bundle):void");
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
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ECommerceIMPhotoPreviewActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
