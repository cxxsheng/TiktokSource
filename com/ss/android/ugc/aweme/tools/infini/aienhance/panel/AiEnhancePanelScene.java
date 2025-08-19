package com.ss.android.ugc.aweme.tools.infini.aienhance.panel;

import X.C0RZT;
import X.C0XNL;
import X.C1373790lkE;
import X.C1373800lkF;
import X.C1373810lkG;
import Y.ACListenerS22S0200000_9;
import Y.ACListenerS41S0200000_29;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ui_component.InfiniSurfaceView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhanceSwitch;
import com.ss.android.ugc.aweme.tools.infini.aienhance.view.KSAdjustBar;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes24.dex */
public final class AiEnhancePanelScene extends UIScene<C1373810lkG, C1373800lkF> {
    public InfiniSurfaceView a;
    public ImageView b;
    public KSAdjustBar c;
    public final C1373790lkE d = new C1373790lkE(this);

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        int iLIZ = C0RZT.LIZ(getSceneContext());
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i = marginLayoutParams.leftMargin;
        int i2 = marginLayoutParams.rightMargin;
        int i3 = marginLayoutParams.bottomMargin;
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams2).setMargins(i, iLIZ, i2, i3);
        view.requestLayout();
        View viewFindViewById = findViewById(R.id.cek);
        Intrinsics.checkNotNull(viewFindViewById);
        ImageView imageView = null;
        if (viewFindViewById == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnCancel");
            viewFindViewById = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.tools.infini.aienhance.panel.AiEnhancePanelScene.onViewCreated.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, AnonymousClass1.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(AnonymousClass1 anonymousClass1, View view2) {
                String simpleName;
                if (!((Boolean) AiEnhancePanelScene.this.getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.aienhance.panel.AiEnhancePanelScene.onViewCreated.1.1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return Boolean.valueOf(((C1373810lkG) obj).LIZ);
                    }
                }).getValue()).booleanValue()) {
                    AiEnhancePanelScene.this.getUiActions().LIZLLL.invoke();
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.aie3.pa.AiEnhancePanelScene$onViewCreated$1", "com_ss_android_ugc_aweme_tools_infini_aienhance_panel_AiEnhancePanelScene$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        View viewFindViewById2 = findViewById(R.id.cej);
        Intrinsics.checkNotNull(viewFindViewById2);
        if (viewFindViewById2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnApply");
            viewFindViewById2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS22S0200000_9(viewFindViewById2, this, 29));
        TextView textView = (TextView) findViewById(R.id._1nj_res_0x7f0ab3e2);
        if (textView != null) {
            textView.setText(AIEnhanceSwitch.LIZJ());
        }
        View viewFindViewById3 = findViewById(R.id.zj_);
        Intrinsics.checkNotNull(viewFindViewById3);
        this.a = (InfiniSurfaceView) viewFindViewById3;
        Function1<SurfaceView, Unit> function1 = getUiActions().LIZ;
        InfiniSurfaceView infiniSurfaceView = this.a;
        if (infiniSurfaceView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
            infiniSurfaceView = null;
        }
        function1.invoke(infiniSurfaceView);
        View viewFindViewById4 = findViewById(R.id.co_);
        Intrinsics.checkNotNull(viewFindViewById4);
        this.b = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.co__res_0x7f0a15f5);
        Intrinsics.checkNotNull(viewFindViewById5);
        if (viewFindViewById5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnCompare");
            viewFindViewById5 = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewFindViewById5, new View.OnTouchListener() { // from class: com.ss.android.ugc.aweme.tools.infini.aienhance.panel.AiEnhancePanelScene.onViewCreated.3
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1 && action != 3) {
                        return true;
                    }
                    AiEnhancePanelScene.this.getUiActions().LJI.invoke();
                    return true;
                }
                if (((Boolean) AiEnhancePanelScene.this.getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.aienhance.panel.AiEnhancePanelScene.onViewCreated.3.1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return Boolean.valueOf(((C1373810lkG) obj).LIZ);
                    }
                }).getValue()).booleanValue()) {
                    return true;
                }
                AiEnhancePanelScene.this.getUiActions().LJFF.invoke();
                return true;
            }
        });
        View viewFindViewById6 = findViewById(R.id.co__res_0x7f0a15f3);
        Intrinsics.checkNotNull(viewFindViewById6);
        KSAdjustBar kSAdjustBar = (KSAdjustBar) viewFindViewById6;
        this.c = kSAdjustBar;
        if (kSAdjustBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adjustBar");
            kSAdjustBar = null;
        }
        kSAdjustBar.setListener(this.d);
        KSAdjustBar kSAdjustBar2 = this.c;
        if (kSAdjustBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adjustBar");
            kSAdjustBar2 = null;
        }
        kSAdjustBar2.setDefaultValue((Integer) getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.aienhance.panel.AiEnhancePanelScene.onViewCreated.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1373810lkG) obj).LIZLLL);
            }
        }).getValue());
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.aienhance.panel.AiEnhancePanelScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1373810lkG) obj).LIZIZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 644), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.aienhance.panel.AiEnhancePanelScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1373810lkG) obj).LIZ);
            }
        }, null, new ALambdaS913S0100000_29(this, 645), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.aienhance.panel.AiEnhancePanelScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1373810lkG) obj).LIZJ);
            }
        }, null, new ALambdaS913S0100000_29(this, 646), 2, null);
        ImageView imageView2 = this.b;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnClear");
        } else {
            imageView = imageView2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS41S0200000_29(imageView, this, 34));
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2db8, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
