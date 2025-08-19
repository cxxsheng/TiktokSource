package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.status;

import X.C0ZAP;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.SearchAITabLoadingConfigExp;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.icon.SearchImageHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class SkeletonStatusViewModuleFactory implements IModule.IFactory {
    public static volatile SkeletonStatusViewModuleFactory LIZ;

    public static SkeletonStatusViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SkeletonStatusViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SkeletonStatusViewModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "skeleton";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "status_view";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        final StatusViewConfig statusViewConfig;
        if (obj instanceof StatusViewConfig) {
            statusViewConfig = (StatusViewConfig) obj;
        } else {
            statusViewConfig = null;
        }
        return new C0ZAP(statusViewConfig) { // from class: X.0ZAS
            public boolean n;

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
            public final void LLLLLLLZIL(C0ZHL moduleContext) {
                Object obj2;
                Object next;
                View feedView;
                Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
                super.LLLLLLLZIL(moduleContext);
                Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
                while (true) {
                    obj2 = null;
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof InterfaceC891850Ys0) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (next instanceof InterfaceC891850Ys0) {
                    obj2 = next;
                }
                InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj2;
                if (interfaceC891850Ys0 != null && (feedView = interfaceC891850Ys0.getFeedView()) != null) {
                    feedView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(feedView.getResources(), R.color.__res_0x7f06013d));
                }
            }

            @Override // X.C0ZAP
            public final View V0(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                if (((Boolean) SearchAITabLoadingConfigExp.LIZ.getValue()).booleanValue()) {
                    int i = 0;
                    Drawable drawableLIZIZ = SearchImageHelper.LIZIZ(context, "search_ai_loading", false, true, 4);
                    if (drawableLIZIZ == null) {
                        return super.V0(context);
                    }
                    this.n = true;
                    FrameLayout frameLayout = new FrameLayout(context);
                    frameLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(frameLayout.getResources(), R.color.__res_0x7f06013d));
                    DuxImageView duxImageView = new DuxImageView(context, null, 6, i);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, new FrameLayout.LayoutParams(-1, -1));
                    duxImageView.setImageDrawable(drawableLIZIZ);
                    duxImageView.setScaleType(ImageView.ScaleType.FIT_START);
                    frameLayout.addView(duxImageView);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new View.OnClickListener() { // from class: X.04ip
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, ViewOnClickListenerC1217604ip.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1217604ip viewOnClickListenerC1217604ip, View view) {
                            String simpleName;
                            viewOnClickListenerC1217604ip.getClass();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC1217604ip.toString());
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.sta12.SkeletonStatusViewModule$getLoadingView$1$1", "com_ss_android_ugc_aweme_discover_ui_feedcontainer_modules_page_module_status_SkeletonStatusViewModule$getLoadingView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    return frameLayout;
                }
                return super.V0(context);
            }

            @Override // X.C0ZAP, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule
            public final C2259708mW I0(Context context) {
                ViewGroup viewGroup;
                C874120YAt c874120YAt;
                Object next;
                Intrinsics.checkNotNullParameter(context, "context");
                C2259808mX c2259808mX = new C2259808mX(context);
                DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
                builderCreateDefaultBuilder.setErrorViewStatus(U0(context));
                builderCreateDefaultBuilder.setEmptyViewStatus(T0(context));
                builderCreateDefaultBuilder.LJIIIZ(V0(context));
                c2259808mX.setBuilder(builderCreateDefaultBuilder);
                if (((Boolean) SearchAITabLoadingConfigExp.LIZ.getValue()).booleanValue() && this.n) {
                    View viewV0 = V0(context);
                    viewV0.setVisibility(8);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewV0, new ViewGroup.LayoutParams(-1, -1));
                    C0ZHL c0zhlB0 = B0();
                    View feedView = null;
                    if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
                        Iterator<T> it = c874120YAt.LIZIZ().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (next instanceof InterfaceC891850Ys0) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        if (!(next instanceof InterfaceC891850Ys0)) {
                            next = null;
                        }
                        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
                        if (interfaceC891850Ys0 != null) {
                            feedView = interfaceC891850Ys0.getFeedView();
                        }
                    }
                    if ((feedView instanceof ViewGroup) && (viewGroup = (ViewGroup) feedView) != null) {
                        viewGroup.addView(viewV0);
                    }
                    c2259808mX.setHidingLoadingView(viewV0);
                }
                return c2259808mX;
            }
        };
    }
}
