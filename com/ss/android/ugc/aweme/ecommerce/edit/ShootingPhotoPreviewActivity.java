package com.ss.android.ugc.aweme.ecommerce.edit;

import X.AbstractActivityC706820RhF;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1389750m9y;
import X.C1893040zFj;
import X.C423810Gcq;
import X.C681920QiB;
import X.C683630Qkw;
import X.C706770RhA;
import Y.ACListenerS32S1100000_13;
import Y.ACListenerS50S0100000_13;
import Y.ACallableS112S0200000_16;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.core.util.Consumer;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.ecommerce.util.ECommerceMobHelper;
import com.ss.android.ugc.aweme.ecommerce.util.ECommerceTrackData;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import defpackage.v2;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ShootingPhotoPreviewActivity extends AbstractActivityC706820RhF {
    public static final /* synthetic */ int p = 0;
    public Map<Integer, View> j = new LinkedHashMap();
    public int k = -1;
    public int l = -1;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9655m;
    public ECommerceTrackData n;
    public boolean o;

    /* renamed from: com.ss.android.ugc.aweme.ecommerce.edit.ShootingPhotoPreviewActivity$onCreate$4, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass4 implements View.OnClickListener {
        public final /* synthetic */ String b;

        public AnonymousClass4(String str) {
            this.b = str;
        }

        /* renamed from: com.ss.android.ugc.aweme.ecommerce.edit.ShootingPhotoPreviewActivity$onCreate$4$1, reason: invalid class name */
        public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
            public final /* synthetic */ String $path;
            public final /* synthetic */ ShootingPhotoPreviewActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ShootingPhotoPreviewActivity shootingPhotoPreviewActivity, String str) {
                super(0, Intrinsics.Kotlin.class, "onNextClick", "onClick$onNextClick(Lcom/ss/android/ugc/aweme/ecommerce/edit/ShootingPhotoPreviewActivity;Ljava/lang/String;)V", 0);
                this.this$0 = shootingPhotoPreviewActivity;
                this.$path = str;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AnonymousClass4.LIZIZ(this.this$0, this.$path);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ViewEventTracker.onViewClick(view);
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                LIZ(this, view);
            } else {
                OperateMonitor.onClick(view, AnonymousClass4.class.getName());
                LIZ(this, view);
            }
        }

        public static final void LIZIZ(ShootingPhotoPreviewActivity shootingPhotoPreviewActivity, String str) {
            shootingPhotoPreviewActivity.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ECommerce");
            sb.append(System.currentTimeMillis());
            sb.append(".jpeg");
            C1893040zFj.LJFF(8, str, StringBuilderCache.release(sb), false, false, null);
            CreativeStyleToastFactory.LIZJ(shootingPhotoPreviewActivity.getApplicationContext(), shootingPhotoPreviewActivity.getString(R.string.__res_0x7f1129b8));
            shootingPhotoPreviewActivity.o = true;
        }

        public static void LIZ(AnonymousClass4 anonymousClass4, View view) {
            String simpleName;
            anonymousClass4.getClass();
            if (C683630Qkw.LIZJ(ShootingPhotoPreviewActivity.this)) {
                LIZIZ(ShootingPhotoPreviewActivity.this, anonymousClass4.b);
            } else {
                C683630Qkw.LJ(ShootingPhotoPreviewActivity.this, new AnonymousClass1(ShootingPhotoPreviewActivity.this, anonymousClass4.b), AFLambdaS310S0000000_13.get$arr$(85));
            }
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(anonymousClass4.toString());
                    sb.append(',');
                    if (view == null) {
                        simpleName = null;
                    } else {
                        simpleName = view.getClass().getSimpleName();
                    }
                    sb.append(simpleName);
                    sb.append(',');
                    sb.append(strLIZ);
                    C0XNL.LIZJ.LIZ(sb.toString());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.eco1.edi.ShootingPhotoPreviewActivity$onCreate$4", "com_ss_android_ugc_aweme_ecommerce_edit_ShootingPhotoPreviewActivity$onCreate$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.eco1.edi.ShootingPhotoPreviewActivity", "com_ss_android_ugc_aweme_ecommerce_edit_ShootingPhotoPreviewActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.eco1.edi.ShootingPhotoPreviewActivity", "com_ss_android_ugc_aweme_ecommerce_edit_ShootingPhotoPreviewActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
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
        if (z) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.back_btn);
            ViewGroup.LayoutParams layoutParams3 = view_$_findCachedViewById.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
            layoutParams4.topMargin = C706770RhA.LJIILIIL(this) + ((int) TypedValue.applyDimension(1, 36, getResources().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById, layoutParams4);
        }
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean booleanExtra;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String name = ShootingPhotoPreviewActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 128);
        this.n = (ECommerceTrackData) getIntent().getParcelableExtra("ecommerce_track_data");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0160);
        Intent intent = getIntent();
        if (intent != null) {
            booleanExtra = intent.getBooleanExtra("is_from_comment_scene", false);
        } else {
            booleanExtra = false;
        }
        this.f9655m = booleanExtra;
        if (booleanExtra) {
            ECommerceTrackData eCommerceTrackData = this.n;
            if (eCommerceTrackData == null) {
                eCommerceTrackData = new ECommerceTrackData(0);
            }
            ECommerceMobHelper.LJIIIIZZ(eCommerceTrackData);
        }
        String stringExtra = getIntent().getStringExtra("arg.image.path");
        AVFrescoHelper.loadBitmapSynchronized(C1389750m9y.LIZLLL(Uri.fromFile(new File(stringExtra))), 0, 0, new Consumer() { // from class: X.0RZb
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                Bitmap bitmap = (Bitmap) obj;
                if (bitmap != null) {
                    Task.call(new ACallableS112S0200000_16(this.LIZ, bitmap, 0), Task.UI_THREAD_EXECUTOR);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.back_btn), new ACListenerS50S0100000_13(this, 86));
        ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.back_btn).getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.leftMargin = C423810Gcq.LIZ(C681920QiB.LIZ(UIUtils.px2dip(this, C706770RhA.LJIIIZ(this))));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.wtb), new AnonymousClass4(stringExtra));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.r_j_res_0x7f0a7862), new ACListenerS32S1100000_13(this, stringExtra, 1));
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
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ShootingPhotoPreviewActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
