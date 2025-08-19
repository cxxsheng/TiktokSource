package com.ss.android.ugc.aweme.servicimpl.aicreation.lora.p033switch;

import X.C0GJP;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C676260QXt;
import X.C677850Qbc;
import X.C706770RhA;
import Y.ACListenerS22S0200000_9;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS46S0100000_9;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.property.PortraitFinishJumpInspiration;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.servicimpl.aicreation.base.BaseAICreationActivity;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes2.dex */
public final class LoraMultiPortraitSaveImgActivity extends BaseAICreationActivity {
    public static final /* synthetic */ int v = 0;
    public View b;
    public SmartImageView c;
    public DuxImageView d;
    public RemoteImageView e;
    public View f;
    public TextView g;
    public TextView h;
    public DuxImageView i;
    public DuxImageView j;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f12251m;
    public String n;
    public long o;
    public boolean p;
    public ObjectAnimator q;
    public boolean r;
    public int s;
    public final SimpleDateFormat k = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA);

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12252t = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 141));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 140));

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        finish();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        ObjectAnimator objectAnimator = this.q;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        overridePendingTransition(0, 0);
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

    @Override // com.ss.android.ugc.aweme.servicimpl.aicreation.base.BaseAICreationActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser1.aic.lor.switch.LoraMultiPortraitSaveImgActivity", "com_ss_android_ugc_aweme_servicimpl_aicreation_lora_switch_LoraMultiPortraitSaveImgActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ser1.aic.lor.switch.LoraMultiPortraitSaveImgActivity", "com_ss_android_ugc_aweme_servicimpl_aicreation_lora_switch_LoraMultiPortraitSaveImgActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Z3(boolean z) {
        int i;
        DuxImageView duxImageView = this.j;
        if (duxImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitDelete");
            duxImageView = null;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        duxImageView.setVisibility(i);
    }

    public final void Y3(boolean z) {
        RemoteImageView remoteImageView = null;
        if (z) {
            DuxImageView duxImageView = this.d;
            if (duxImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("portraitSaveLocal");
                duxImageView = null;
            }
            duxImageView.setVisibility(8);
            RemoteImageView remoteImageView2 = this.e;
            if (remoteImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("portraitSaveLoading");
            } else {
                remoteImageView = remoteImageView2;
            }
            remoteImageView.setVisibility(0);
            return;
        }
        DuxImageView duxImageView2 = this.d;
        if (duxImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitSaveLocal");
            duxImageView2 = null;
        }
        duxImageView2.setVisibility(0);
        RemoteImageView remoteImageView3 = this.e;
        if (remoteImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitSaveLoading");
        } else {
            remoteImageView = remoteImageView3;
        }
        remoteImageView.setVisibility(8);
    }

    public final void showLoadAnim(final View view) {
        ObjectAnimator objectAnimator = this.q;
        if (objectAnimator != null) {
            objectAnimator.start();
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "rotation", 0.0f, 360.0f);
        objectAnimatorOfFloat.setDuration(600L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.start();
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.06Oe
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setAlpha(1.0f);
                view.setRotation(0.0f);
                view.setVisibility(0);
            }
        });
        this.q = objectAnimatorOfFloat;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean booleanExtra;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String name = LoraMultiPortraitSaveImgActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT != 26) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
        }
        int i = 0;
        overridePendingTransition(0, 0);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0125);
        Intent intent = getIntent();
        if (intent != null) {
            booleanExtra = intent.getBooleanExtra("force_dark", true);
        } else {
            booleanExtra = true;
        }
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!booleanExtra);
        immersionBarWith.init();
        int iLJIILIIL = C706770RhA.LJIILIIL(this);
        ViewGroup.LayoutParams layoutParams = findViewById(R.id._2au_res_0x7f0ab82b).getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = iLJIILIIL;
        }
        View viewFindViewById = findViewById(R.id.uci);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.b = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.uc2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.c = (SmartImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.uc3);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.d = (DuxImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.uc5);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.e = (RemoteImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.jxg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.f = viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.ucl);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.g = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.rxk);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.h = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.ucj);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.i = (DuxImageView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.ucm);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.j = (DuxImageView) viewFindViewById9;
        this.r = getIntent().getBooleanExtra("from_portrait_archives_page", false);
        boolean booleanExtra2 = getIntent().getBooleanExtra("is_default_portrait", false);
        if (!this.r) {
            String string = getString(R.string.__res_0x7f116b66);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            X3(string, true, false);
            Z3(false);
        } else if (booleanExtra2) {
            String string2 = getString(R.string.__res_0x7f110400);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            X3(string2, true, false);
            Z3(true);
        } else {
            String string3 = getString(R.string.__res_0x7f1103ff);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            X3(string3, false, true);
            Z3(true);
        }
        this.l = getIntent().getStringExtra("portrait_img_url");
        this.f12251m = getIntent().getStringExtra("portrait_img_watermark_url");
        this.n = getIntent().getStringExtra("model_id");
        this.o = getIntent().getLongExtra("create_time", 0L);
        this.p = getIntent().getBooleanExtra("is_show_generate_btn", false);
        this.s = getIntent().getIntExtra("daily_remaining_times", 0);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) this.l);
        lightenImageRequestBuilderLoad.callerId("LoraMultiPortraitSaveImgActivity");
        SmartImageView smartImageView = this.c;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitPreview");
            smartImageView = null;
        }
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f0804e4);
        lightenImageRequestBuilderLoad.LJIJI = R.drawable.__res_0x7f0804e4;
        lightenImageRequestBuilderLoad.display();
        if (this.o != 0) {
            TextView textView = this.g;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createTimeTextView");
                textView = null;
            }
            textView.setVisibility(0);
            TextView textView2 = this.g;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createTimeTextView");
                textView2 = null;
            }
            textView2.setText(getString(R.string.__res_0x7f1103fe, this.k.format(new Date(this.o * 1000))));
        } else {
            TextView textView3 = this.g;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createTimeTextView");
                textView3 = null;
            }
            textView3.setVisibility(8);
        }
        View view = this.b;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backBtn");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 3742));
        DuxImageView duxImageView = this.d;
        if (duxImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitSaveLocal");
            duxImageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS46S0100000_9(this, 19));
        if (((Boolean) PortraitFinishJumpInspiration.LIZ.getValue()).booleanValue()) {
            if (this.p) {
                View view2 = this.f;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("generateBtn");
                    view2 = null;
                }
                view2.setBackgroundTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061414)));
                View viewFindViewById10 = findViewById(R.id.jxl);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
                ((TextView) viewFindViewById10).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061415));
            }
            View view3 = this.f;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("generateBtn");
                view3 = null;
            }
            if (!this.p) {
                i = 8;
            }
            view3.setVisibility(i);
            View view4 = this.f;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("generateBtn");
                view4 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.lora.switch.LoraMultiPortraitSaveImgActivity$initClickListener$3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    ViewEventTracker.onViewClick(view5);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view5);
                    } else {
                        OperateMonitor.onClick(view5, LoraMultiPortraitSaveImgActivity$initClickListener$3.class.getName());
                        LIZ(this, view5);
                    }
                }

                public static void LIZ(LoraMultiPortraitSaveImgActivity$initClickListener$3 loraMultiPortraitSaveImgActivity$initClickListener$3, View view5) {
                    String str = loraMultiPortraitSaveImgActivity$initClickListener$3.a.n;
                    if (str != null) {
                        C0GJP.LJIIIIZZ(str);
                        C0GJP.LJIIIZ(str);
                    }
                    String simpleName = null;
                    IExternalService.Companion.asyncSpi(null).execute(new ALambdaS893S0100000_9(this, 399));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(loraMultiPortraitSaveImgActivity$initClickListener$3.toString());
                            sb.append(',');
                            if (view5 != null) {
                                simpleName = view5.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.lor.switch.LoraMultiPortraitSaveImgActivity$initClickListener$3", "com_ss_android_ugc_aweme_servicimpl_aicreation_lora_switch_LoraMultiPortraitSaveImgActivity$initClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        } else {
            View view5 = this.f;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("generateBtn");
                view5 = null;
            }
            view5.setVisibility(8);
        }
        DuxImageView duxImageView2 = this.i;
        if (duxImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitCheckBox");
            duxImageView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView2, new ACListenerS22S0200000_9(duxImageView2, this, 11));
        DuxImageView duxImageView3 = this.j;
        if (duxImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitDelete");
            duxImageView3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView3, new ACListenerS22S0200000_9(duxImageView3, this, 12));
        if (this.r) {
            AIGCMobUtils.LJJLL(1, null, "ai_record", null);
        }
    }

    public final void a4(String str, boolean z) {
        C677850Qbc c677850Qbc = new C677850Qbc();
        c677850Qbc.LIZ.LIZ = str;
        c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
        if (z) {
            c677850Qbc.LIZ.LIZLLL = ContextCompat.getDrawable(this, R.drawable.__res_0x7f082943);
        }
        CreativeStyleToastFactory.LIZ(this, c677850Qbc).show();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), LoraMultiPortraitSaveImgActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void X3(String str, boolean z, boolean z2) {
        int iIntValue;
        TextView textView = this.h;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitTitle");
            textView = null;
        }
        textView.setText(str);
        int i = 8;
        if (this.r) {
            TextView textView3 = this.h;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("portraitTitle");
                textView3 = null;
            }
            TextView textView4 = this.h;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("portraitTitle");
                textView4 = null;
            }
            textView3.setTypeface(textView4.getTypeface(), 1);
            DuxImageView duxImageView = this.i;
            if (duxImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("portraitCheckBox");
                duxImageView = null;
            }
            if (z2) {
                i = 0;
            }
            duxImageView.setVisibility(i);
            if (z) {
                duxImageView.setBackgroundResource(R.drawable.__res_0x7f084929);
                duxImageView.setClickable(false);
            }
            if (z2) {
                iIntValue = ((Number) this.f12252t.getValue()).intValue();
            } else {
                iIntValue = ((Number) this.u.getValue()).intValue();
            }
            TextView textView5 = this.h;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("portraitTitle");
            } else {
                textView2 = textView5;
            }
            ViewExKt.LIZIZ(iIntValue, textView2);
            return;
        }
        DuxImageView duxImageView2 = this.i;
        if (duxImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitCheckBox");
            duxImageView2 = null;
        }
        duxImageView2.setVisibility(8);
        TextView textView6 = this.h;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("portraitTitle");
        } else {
            textView2 = textView6;
        }
        ViewExKt.LIZIZ(((Number) this.u.getValue()).intValue(), textView2);
    }
}
