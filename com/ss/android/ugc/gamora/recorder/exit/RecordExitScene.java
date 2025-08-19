package com.ss.android.ugc.gamora.recorder.exit;

import X.C05U6;
import X.C0QLV;
import X.C0XNL;
import X.C687690QrU;
import X.C689040Qtf;
import X.C692300Qyv;
import Y.AObjectS286S0100000_16;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.property.ToolsPreloadConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.RecordPageEnableAndInflater;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.view.widget.AVAutoRTLImageView;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS40S0100100_12;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes9.dex */
public final class RecordExitScene extends Scene {
    public final Function1<View, Unit> a;
    public final C692300Qyv<Drawable> b;
    public final C692300Qyv<Pair<Float, Float>> c;
    public final C689040Qtf<Boolean> d;
    public final ShortVideoContext e;
    public final Function0<Boolean> f;
    public final MutableLiveData<AVAutoRTLImageView> g;
    public final MutableLiveData h;
    public AVAutoRTLImageView i;
    public Drawable j;
    public final Lazy k;

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
    }

    @Override // com.bytedance.scene.Scene
    public final void onVisibleChanged(boolean z) {
        super.onVisibleChanged(z);
        is(z);
    }

    public final void is(boolean z) {
        int i;
        AVAutoRTLImageView aVAutoRTLImageView = this.i;
        if (aVAutoRTLImageView == null) {
            return;
        }
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        aVAutoRTLImageView.setImportantForAccessibility(i);
        if (!z) {
            AVAutoRTLImageView aVAutoRTLImageView2 = this.i;
            if (aVAutoRTLImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeRecordView");
                aVAutoRTLImageView2 = null;
            }
            aVAutoRTLImageView2.performAccessibilityAction(128, null);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        final long jCurrentTimeMillis;
        Intent intent;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id.lj2);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        AVAutoRTLImageView aVAutoRTLImageView = (AVAutoRTLImageView) viewRequireViewById;
        this.i = aVAutoRTLImageView;
        MutableLiveData<AVAutoRTLImageView> mutableLiveData = this.g;
        AVAutoRTLImageView aVAutoRTLImageView2 = null;
        if (aVAutoRTLImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeRecordView");
            aVAutoRTLImageView = null;
        }
        mutableLiveData.setValue(aVAutoRTLImageView);
        AVAutoRTLImageView aVAutoRTLImageView3 = this.i;
        if (aVAutoRTLImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeRecordView");
            aVAutoRTLImageView3 = null;
        }
        ViewGroup.LayoutParams layoutParams = aVAutoRTLImageView3.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (!StudioCreateCameraSpecificationsRecord.LIZ()) {
                marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
        }
        this.b.observe(this, new AObjectS286S0100000_16(this, 735));
        this.c.observe(this, new AObjectS286S0100000_16(this, 736));
        this.d.observe(this, new AObjectS286S0100000_16(this, 737));
        Activity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null) {
            jCurrentTimeMillis = intent.getLongExtra("extra_start_record_time", 0L);
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        AVAutoRTLImageView aVAutoRTLImageView4 = this.i;
        if (aVAutoRTLImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeRecordView");
            aVAutoRTLImageView4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(aVAutoRTLImageView4, new View.OnClickListener() { // from class: com.ss.android.ugc.gamora.recorder.exit.RecordExitScene.onActivityCreated.5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass5.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass5 anonymousClass5, View view) {
                String simpleName;
                anonymousClass5.getClass();
                CreativeMonitorExperiment.LJII("close_video_shoot_page", new ALambdaS40S0100100_12(RecordExitScene.this, jCurrentTimeMillis, 25));
                RecordExitScene.this.a.invoke(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass5.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.exi1.RecordExitScene$onActivityCreated$5", "com_ss_android_ugc_gamora_recorder_exit_RecordExitScene$onActivityCreated$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        AVAutoRTLImageView aVAutoRTLImageView5 = this.i;
        if (aVAutoRTLImageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeRecordView");
            aVAutoRTLImageView5 = null;
        }
        C05U6.LIZ(aVAutoRTLImageView5);
        AVAutoRTLImageView aVAutoRTLImageView6 = this.i;
        if (aVAutoRTLImageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeRecordView");
        } else {
            aVAutoRTLImageView2 = aVAutoRTLImageView6;
        }
        this.j = aVAutoRTLImageView2.getDrawable();
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ((Handler) this.k.getValue()).post(new Runnable() { // from class: X.0QkO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AVAutoRTLImageView aVAutoRTLImageView = this.a.i;
                if (aVAutoRTLImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("closeRecordView");
                    aVAutoRTLImageView = null;
                }
                aVAutoRTLImageView.requestFocus();
            }
        });
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (ToolsPreloadConfig.LIZIZ(false, false) && C687690QrU.LIZJ()) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            return C687690QrU.LIZIZ(R.layout.__res_0x7f0d2e8a, activityRequireActivity);
        }
        if ((requireActivity() instanceof C0QLV) && (RecordPageEnableAndInflater.LIZ() || RecordPageEnableAndInflater.LIZIZ())) {
            ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
            Intrinsics.checkNotNull(componentCallbacks2RequireActivity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ainflate.AsyncInflaterOwner");
            return ((C0QLV) componentCallbacks2RequireActivity).getInflater().LIZ(R.layout.__res_0x7f0d2e8a);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e8a, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecordExitScene(ObjectContainer diContainer, Function1<? super View, Unit> exitRecord, C692300Qyv<Drawable> exitDrawable, C692300Qyv<Pair<Float, Float>> closeAlphaAnim, C689040Qtf<Boolean> enableTopMarginEvent, ShortVideoContext shortVideoContext, Function0<Boolean> isPropPanelOpen) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(exitRecord, "exitRecord");
        Intrinsics.checkNotNullParameter(exitDrawable, "exitDrawable");
        Intrinsics.checkNotNullParameter(closeAlphaAnim, "closeAlphaAnim");
        Intrinsics.checkNotNullParameter(enableTopMarginEvent, "enableTopMarginEvent");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(isPropPanelOpen, "isPropPanelOpen");
        this.a = exitRecord;
        this.b = exitDrawable;
        this.c = closeAlphaAnim;
        this.d = enableTopMarginEvent;
        this.e = shortVideoContext;
        this.f = isPropPanelOpen;
        MutableLiveData<AVAutoRTLImageView> mutableLiveData = new MutableLiveData<>();
        this.g = mutableLiveData;
        this.h = mutableLiveData;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1238));
    }
}
