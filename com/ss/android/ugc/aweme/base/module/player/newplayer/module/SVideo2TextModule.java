package com.ss.android.ugc.aweme.base.module.player.newplayer.module;

import X.C863280Xn1;
import X.C863580XnV;
import X.C865830Xr8;
import X.InterfaceC863380XnB;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SVideo2TextModule extends SearchBaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SVideo2TextModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new SearchBasePresenter() { // from class: X.0Xqy
            public C865740Xqz i;

            @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
            public final void Y(SearchCardParams model) {
                C865780Xr3 c865780Xr3;
                String strLIZIZ;
                C865750Xr0 c865750Xr0;
                Intrinsics.checkNotNullParameter(model, "model");
                C865830Xr8 c865830Xr8 = model.b;
                if (c865830Xr8 == null) {
                    return;
                }
                C863580XnV c863580XnV = c865830Xr8.LIZ;
                if (c863580XnV != null && (c865750Xr0 = c863580XnV.LIZLLL) != null) {
                    c865780Xr3 = c865750Xr0.LIZ;
                } else {
                    c865780Xr3 = null;
                }
                ViewGroup viewGroup = (ViewGroup) getQuery().findViewByIdFromParent(R.id.lk0);
                if (viewGroup != null) {
                    this.i = new C865740Xqz(viewGroup);
                }
                C865740Xqz c865740Xqz = this.i;
                if (c865740Xqz != null) {
                    c865740Xqz.LIZLLL();
                    if (c865780Xr3 != null) {
                        ViewOnClickListenerC1198504fk clickListener = new View.OnClickListener() { // from class: X.04fk
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                ViewEventTracker.onViewClick(view);
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view);
                                } else {
                                    OperateMonitor.onClick(view, ViewOnClickListenerC1198504fk.class.getName());
                                    LIZ(this, view);
                                }
                            }

                            public static void LIZ(ViewOnClickListenerC1198504fk viewOnClickListenerC1198504fk, View view) {
                                String simpleName;
                                viewOnClickListenerC1198504fk.getClass();
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",2,");
                                        sb.append(viewOnClickListenerC1198504fk.toString());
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
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.pl.newplayer.mod.SVideo2Video2TextPresenter$onBindSafe$1$1$1", "com_ss_android_ugc_aweme_base_module_player_newplayer_module_SVideo2Video2TextPresenter$onBindSafe$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        };
                        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
                        if (C863280Xn1.LIZ && (strLIZIZ = c865780Xr3.LIZIZ()) != null) {
                            int i = C331401Af.LIZ;
                            if (i != 1) {
                                if (i == 2 && !c865780Xr3.LIZ()) {
                                    c865740Xqz.LIZJ();
                                    c865740Xqz.LJI = Integer.valueOf(c865740Xqz.LIZ.getHeight());
                                    c865740Xqz.LIZ.addOnLayoutChangeListener(c865740Xqz.LJIIIIZZ);
                                    ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c865740Xqz.LIZ, R.id.rd1);
                                    if (viewGroup2 != null) {
                                        c865740Xqz.LIZIZ = viewGroup2;
                                        c865740Xqz.LJII = Integer.valueOf(viewGroup2.getHeight());
                                        viewGroup2.addOnLayoutChangeListener(c865740Xqz.LJIIIZ);
                                    }
                                    c865740Xqz.LIZIZ();
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c865740Xqz.LIZ, R.id.ruu);
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                                    }
                                } else {
                                    return;
                                }
                            } else {
                                c865740Xqz.LIZJ();
                                ViewGroup viewGroup3 = c865740Xqz.LIZJ;
                                if (viewGroup3 != null) {
                                    ViewGroup.LayoutParams layoutParams = viewGroup3.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                    marginLayoutParams.topMargin = C865740Xqz.LJIIJJI;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup3, marginLayoutParams);
                                }
                            }
                            ViewGroup viewGroup4 = c865740Xqz.LIZJ;
                            if (viewGroup4 != null) {
                                TextView textView = c865740Xqz.LJ;
                                if (textView != null) {
                                    textView.setText(strLIZIZ);
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup4, clickListener);
                                c865740Xqz.LIZ.addView(viewGroup4);
                            }
                        }
                    }
                }
            }
        };
    }

    public SVideo2TextModule() {
        super(null, 0, null, null, 15);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        C865830Xr8 config;
        C863580XnV c863580XnV;
        if (qModel == null || (config = ((InterfaceC863380XnB) qModel).getConfig()) == null || (c863580XnV = config.LIZ) == null || c863580XnV.LIZLLL == null || !C863280Xn1.LIZ) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FrameLayout(context);
    }
}
