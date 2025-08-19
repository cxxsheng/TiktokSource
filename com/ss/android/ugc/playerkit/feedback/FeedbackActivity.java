package com.ss.android.ugc.playerkit.feedback;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1489905le;
import X.C1490405lj;
import X.C1506605oL;
import X.C20059413Tx;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.feedback.IFeedbackController;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.playerkit.radar.UnknownError;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public final class FeedbackActivity extends AppCompatActivity {
    public static final /* synthetic */ int b = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(194));

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        Set<String> set = C1489905le.e;
        C1489905le.e.clear();
        IFeedbackController iFeedbackControllerLJ = C20059413Tx.LJ();
        if (iFeedbackControllerLJ != null) {
            iFeedbackControllerLJ.release();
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.fee2.FeedbackActivity", "com_ss_android_ugc_playerkit_feedback_FeedbackActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.pla3.fee2.FeedbackActivity", "com_ss_android_ugc_playerkit_feedback_FeedbackActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = FeedbackActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        Window window = getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        C1490405lj.LIZ(window);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d3510);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.iv_back), new ACListenerS40S0100000_2(this, 4466));
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.jp4, (Fragment) this.a.getValue());
        fragmentTransactionBeginTransaction.commit();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), FeedbackActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) throws Resources.NotFoundException {
        String[] stringArrayExtra;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        final Uri data;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("FeedbackActivity");
        }
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i != 10) {
                if (i == 11 && intent != null && (data = intent.getData()) != null) {
                    final C1506605oL c1506605oL = (C1506605oL) this.a.getValue();
                    c1506605oL.getClass();
                    if (c1506605oL.e.add(data)) {
                        View view = c1506605oL.g;
                        if (view == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rootView");
                            view = null;
                        }
                        final GridLayout gridLayout = (GridLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j2r);
                        final int dimensionPixelSize = c1506605oL.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070000);
                        TimonTransmit.android_view_View_post(gridLayout, new Runnable() { // from class: X.05oP
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws Throwable {
                                int width = (gridLayout.getWidth() - (dimensionPixelSize * 5)) / 4;
                                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c1506605oL.getContext()), R.layout.__res_0x7f0d3517, gridLayout, false);
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag(data);
                                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mjh);
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j8__res_0x7f0a4559);
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setTag(data);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS16S0200000_2(gridLayout, c1506605oL, 1211));
                                GridLayout.LayoutParams layoutParams = new GridLayout.LayoutParams();
                                layoutParams.width = width;
                                layoutParams.height = width;
                                int i3 = dimensionPixelSize;
                                layoutParams.setMargins(0, 0, i3, i3);
                                gridLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
                                IFeedbackController iFeedbackControllerLJ = C20059413Tx.LJ();
                                if (iFeedbackControllerLJ != null) {
                                    Uri uri = data;
                                    Intrinsics.checkNotNull(imageView);
                                    iFeedbackControllerLJ.loadImageInto(uri, imageView);
                                }
                                IFeedbackController iFeedbackControllerLJ2 = C20059413Tx.LJ();
                                if (iFeedbackControllerLJ2 != null) {
                                    Uri uri2 = data;
                                    final C1506605oL c1506605oL2 = c1506605oL;
                                    final GridLayout gridLayout2 = gridLayout;
                                    iFeedbackControllerLJ2.uploadImage(uri2, new InterfaceC373150EdK<C0KUX>() { // from class: X.05oQ
                                        @Override // X.InterfaceC373150EdK
                                        public final void LIZ(C0KUX result) {
                                            Intrinsics.checkNotNullParameter(result, "result");
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pf1).setVisibility(8);
                                            ((ArrayList) c1506605oL2.f).add(result);
                                        }

                                        @Override // X.InterfaceC373150EdK
                                        public final void LIZIZ(Throwable error) {
                                            Intrinsics.checkNotNullParameter(error, "error");
                                            SimRadar.errorScan("Feedback", "uploadScreenShot-failure", new UnknownError(error), new Object[0]);
                                            C1490405lj.LIZIZ(R.string.__res_0x7f1183e4);
                                            Set<Uri> set = c1506605oL2.e;
                                            Object tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getTag();
                                            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type android.net.Uri");
                                            set.remove(tag);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(gridLayout2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pf1).setVisibility(8);
                                        }
                                    });
                                }
                            }
                        });
                    } else {
                        C1490405lj.LIZIZ(R.string.__res_0x7f118bc4);
                    }
                }
            } else if (intent != null && (stringArrayExtra = intent.getStringArrayExtra("select_history_result")) != null) {
                C1506605oL c1506605oL2 = (C1506605oL) this.a.getValue();
                List histories = ArraysKt___ArraysKt.toList(stringArrayExtra);
                c1506605oL2.getClass();
                Intrinsics.checkNotNullParameter(histories, "histories");
                TextView textView = c1506605oL2.d;
                if (textView != null) {
                    if (!histories.isEmpty()) {
                        textView.setVisibility(0);
                        textView.setText(c1506605oL2.getString(R.string.__res_0x7f117a9b, String.valueOf(histories.size())));
                    } else {
                        textView.setVisibility(8);
                    }
                }
                TextView textView2 = c1506605oL2.d;
                if (textView2 != null) {
                    textView2.setTag(histories.toString());
                }
                View view2 = c1506605oL2.h;
                if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.nhz)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setActivated(false);
                }
                c1506605oL2.h = c1506605oL2.d;
                c1506605oL2.wV();
            }
        }
        SceneContextTracker.pop(zPush);
    }
}
