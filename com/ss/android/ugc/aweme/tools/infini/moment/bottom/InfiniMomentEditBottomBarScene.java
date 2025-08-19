package com.ss.android.ugc.aweme.tools.infini.moment.bottom;

import X.C0XNL;
import X.C1258004pL;
import X.C2268221DjV;
import X.C405860Foz;
import X.C563750Lx4;
import X.C679490QeG;
import X.C695920RBj;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editframe.InfiniRecordPreloadEditPageViews;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.serviceimpl.FamiliarToolsToolsServiceImpl;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes24.dex */
public final class InfiniMomentEditBottomBarScene extends UIScene<C405860Foz, C1258004pL> {
    public View a;
    public View b;
    public View c;
    public View d;
    public StyleTextView e;

    public static void LLJJIJIIJIL(InfiniMomentEditBottomBarScene infiniMomentEditBottomBarScene) {
        String string;
        Activity activity = infiniMomentEditBottomBarScene.getActivity();
        if (activity != null) {
            C2268221DjV.LIZ().getStoryPublishService().getClass();
            int iLIZJ = FamiliarToolsToolsServiceImpl.LJIIIZ().LIZJ();
            if (iLIZJ > 0) {
                string = activity.getString(R.string.__res_0x7f1114b8, Integer.valueOf(iLIZJ));
            } else {
                string = activity.getString(R.string.__res_0x7f1114b7);
            }
            Intrinsics.checkNotNull(string);
            StyleTextView styleTextView = infiniMomentEditBottomBarScene.e;
            if (styleTextView != null) {
                C563750Lx4.LIZ(styleTextView);
                StyleTextView styleTextView2 = infiniMomentEditBottomBarScene.e;
                if (styleTextView2 != null) {
                    styleTextView2.setText(string);
                }
                StyleTextView styleTextView3 = infiniMomentEditBottomBarScene.e;
                if (styleTextView3 != null) {
                    styleTextView3.setContentDescription(string);
                    return;
                }
                return;
            }
            TextView textView = (TextView) activity.findViewById(R.id._2v4_res_0x7f0abb85);
            if (textView == null) {
                return;
            }
            C563750Lx4.LIZ(textView);
            textView.setText(string);
            textView.setContentDescription(string);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.a = findViewById(R.id.mur);
        this.b = findViewById(R.id.nd5);
        this.c = findViewById(R.id.mv5);
        this.d = findViewById(R.id.nap);
        this.e = (StyleTextView) findViewById(R.id._2v4_res_0x7f0abb85);
        View view2 = this.a;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 4270));
        }
        View view3 = this.b;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 4271));
        }
        View view4 = this.c;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS40S0100000_2(this, 4272));
        }
        View view5 = this.d;
        if (view5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.tools.infini.moment.bottom.InfiniMomentEditBottomBarScene.onViewCreated.4

                /* renamed from: com.ss.android.ugc.aweme.tools.infini.moment.bottom.InfiniMomentEditBottomBarScene$onViewCreated$4$1, reason: invalid class name */
                /* loaded from: classes24.dex */
                public /* synthetic */ class AnonymousClass1 extends AdaptedFunctionReference implements Function0<Unit> {
                    public AnonymousClass1(Object obj) {
                        super(0, obj, InfiniMomentEditBottomBarScene.class, "refreshCount", "refreshCount(Landroid/app/Activity;)V", 0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        InfiniMomentEditBottomBarScene.LLJJIJIIJIL((InfiniMomentEditBottomBarScene) this.receiver);
                    }
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view6) {
                    ViewEventTracker.onViewClick(view6);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view6);
                    } else {
                        OperateMonitor.onClick(view6, AnonymousClass4.class.getName());
                        LIZ(this, view6);
                    }
                }

                public static void LIZ(AnonymousClass4 anonymousClass4, View view6) {
                    String simpleName;
                    InfiniMomentEditBottomBarScene.this.getUiActions().LIZLLL.invoke(new AnonymousClass1(InfiniMomentEditBottomBarScene.this));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass4.toString());
                            sb.append(',');
                            if (view6 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view6.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.mom.bot.InfiniMomentEditBottomBarScene$onViewCreated$4", "com_ss_android_ugc_aweme_tools_infini_moment_bottom_InfiniMomentEditBottomBarScene$onViewCreated$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        LLJJIJIIJIL(this);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.moment.bottom.InfiniMomentEditBottomBarScene.onViewCreated.5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C405860Foz) obj).LIZ);
            }
        }, null, new ALambdaS913S0100000_29(this, 932), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Object reuseViewWithActvity$default;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (InfiniRecordPreloadEditPageViews.LIZ() && getActivity() != null && C679490QeG.LIZ(this)) {
            Nita nita = Nita.INSTANCE;
            String string = C695920RBj.class.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            AbsGlobalNitaView absGlobalNitaView = (AbsGlobalNitaView) nita.getNitaView(string);
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            reuseViewWithActvity$default = AbsGlobalNitaView.getReuseViewWithActvity$default(absGlobalNitaView, R.layout.__res_0x7f0d2e2a, activity, false, 4, null);
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e2a, container, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            reuseViewWithActvity$default = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        Intrinsics.checkNotNull(reuseViewWithActvity$default, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) reuseViewWithActvity$default;
    }
}
