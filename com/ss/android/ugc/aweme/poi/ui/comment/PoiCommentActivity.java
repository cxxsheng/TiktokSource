package com.ss.android.ugc.aweme.poi.ui.comment;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1493205mB;
import X.C1493805mH;
import X.C1494105mK;
import X.C1494305mM;
import X.InterfaceC1493605mF;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS142S0100000_2;
import Y.AObjectS64S0200000_2;
import Y.ATListenerS613S0100000_2;
import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.CheckedTextView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.poi.bean.PoiCommentData;
import com.ss.android.ugc.aweme.poi.ui.comment.PoiCommentActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public final class PoiCommentActivity extends AmeSSActivity {
    public Map<Integer, View> a = new LinkedHashMap();
    public C1494105mK b;
    public CommentGradeAutoWarpAdapter c;

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.slide_out_right);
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

    public final void X3() {
        Dialog dialog = new Dialog(this, R.style.__res_0x7f120a0d);
        dialog.setContentView(R.layout.__res_0x7f0d28b4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dialog.findViewById(R.id.sib), new ACListenerS16S0200000_2(dialog, this, 881));
        dialog.setCancelable(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ui.com4.PoiCommentActivity", "com_ss_android_ugc_aweme_poi_ui_comment_PoiCommentActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.ui.com4.PoiCommentActivity", "com_ss_android_ugc_aweme_poi_ui_comment_PoiCommentActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = PoiCommentActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        overridePendingTransition(R.anim.slide_in_right, 0);
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d295d);
        C1494105mK c1494105mK = (C1494105mK) ViewModelProviders.of(this).get(C1494105mK.class);
        this.b = c1494105mK;
        C1494105mK c1494105mK2 = null;
        if (c1494105mK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1494105mK = null;
        }
        ForegroundColorSpan foregroundColorSpan = C1494105mK.i;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        c1494105mK.h = C1494305mM.LIZ(intent);
        _$_findCachedViewById(R.id.container).setVisibility(4);
        C1494105mK c1494105mK3 = this.b;
        if (c1494105mK3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1494105mK3 = null;
        }
        PoiCommentData poiCommentData = c1494105mK3.h;
        if (poiCommentData != null) {
            ((TextView) _$_findCachedViewById(R.id.hx2)).addTextChangedListener(new C1493205mB() { // from class: X.05m0
                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    boolean z;
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                    if (editable == null) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(editable.length());
                    sb.append("/500");
                    ((TextView) this.a._$_findCachedViewById(R.id._0a__res_0x7f0aab95)).setText(StringBuilderCache.release(sb));
                    CheckedTextView checkedTextView = (CheckedTextView) this.a._$_findCachedViewById(R.id._0e6_res_0x7f0aac32);
                    if (editable.length() <= 500) {
                        z = true;
                    } else {
                        z = false;
                    }
                    checkedTextView.setChecked(z);
                    TextView textView = (TextView) this.a._$_findCachedViewById(R.id._0a__res_0x7f0aab95);
                    if (editable.length() > 500) {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f0601e7);
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f060192);
                    }
                    textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                    View view_$_findCachedViewById = this.a._$_findCachedViewById(R.id.fn);
                    final PoiCommentActivity poiCommentActivity = this.a;
                    TimonTransmit.android_view_View_post(view_$_findCachedViewById, new Runnable() { // from class: X.05m4
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ScrollView scrollView = (ScrollView) poiCommentActivity._$_findCachedViewById(R.id.fn);
                            if (scrollView != null) {
                                scrollView.fullScroll(130);
                            }
                        }
                    });
                    if (editable.length() > 0) {
                        C1494105mK c1494105mK4 = this.a.b;
                        if (c1494105mK4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            c1494105mK4 = null;
                        }
                        if (!c1494105mK4.g) {
                            c1494105mK4.g = true;
                            c1494105mK4.Yk1("click_comment_bar_text", null);
                        }
                    }
                }
            });
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(_$_findCachedViewById(R.id.hx2), new ATListenerS613S0100000_2(this, 7));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.iv_close), new ACListenerS40S0100000_2(this, 3423));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._0e6_res_0x7f0aac32), new ACListenerS16S0200000_2(this, poiCommentData, 886));
            DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.ec4);
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this);
            builderCreateDefaultBuilder.useDefaultLoadingView();
            builderCreateDefaultBuilder.setColorMode(0);
            builderCreateDefaultBuilder.LIZLLL(R.string.__res_0x7f11b495, new ACListenerS16S0200000_2(this, poiCommentData, 887));
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(this, 319);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ece), new ACListenerS40S0100000_2(aLambdaS886S0100000_2, (Function1<? super View, Unit>) 3418));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.zxg), new ACListenerS40S0100000_2(aLambdaS886S0100000_2, (Function1<? super View, Unit>) 3418));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.j71), new ACListenerS40S0100000_2(aLambdaS886S0100000_2, (Function1<? super View, Unit>) 3418));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.fn), new ACListenerS40S0100000_2(aLambdaS886S0100000_2, (Function1<? super View, Unit>) 3418));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.wy1), new ACListenerS40S0100000_2(aLambdaS886S0100000_2, (Function1<? super View, Unit>) 3418));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.container), new ACListenerS40S0100000_2(aLambdaS886S0100000_2, (Function1<? super View, Unit>) 3418));
            ((DmtStatusView) _$_findCachedViewById(R.id.ec4)).showLoading();
            C1494105mK c1494105mK4 = this.b;
            if (c1494105mK4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c1494105mK4 = null;
            }
            c1494105mK4.b.observe(this, new AObjectS64S0200000_2(poiCommentData, this, 5));
            C1494105mK c1494105mK5 = this.b;
            if (c1494105mK5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c1494105mK5 = null;
            }
            c1494105mK5.c.observe(this, new AObjectS142S0100000_2(this, 93));
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Window window = getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
            InterfaceC1493605mF interfaceC1493605mF = new InterfaceC1493605mF() { // from class: X.05m7
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:21:0x00bd  */
                @Override // X.InterfaceC1493605mF
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(X.C1492905m8 r9) {
                    /*
                        Method dump skipped, instructions count: 261
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1492805m7.LIZ(X.05m8):void");
                }
            };
            C1493805mH c1493805mH = new C1493805mH(window);
            c1493805mH.b = interfaceC1493605mF;
            getLifecycle().addObserver(c1493805mH);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.05ke
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    View view_$_findCachedViewById = this.a._$_findCachedViewById(R.id.fn);
                    final PoiCommentActivity poiCommentActivity = this.a;
                    TimonTransmit.android_view_View_post(view_$_findCachedViewById, new Runnable() { // from class: X.05kf
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ScrollView scrollView = (ScrollView) poiCommentActivity._$_findCachedViewById(R.id.fn);
                            if (scrollView != null) {
                                scrollView.fullScroll(130);
                            }
                        }
                    });
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), 9216);
            getWindow().setStatusBarColor(0);
            C1494105mK c1494105mK6 = this.b;
            if (c1494105mK6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                c1494105mK2 = c1494105mK6;
            }
            c1494105mK2.al1(poiCommentData.getSourceType(), poiCommentData.getPoiId(), poiCommentData.getSourceId());
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PoiCommentActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
