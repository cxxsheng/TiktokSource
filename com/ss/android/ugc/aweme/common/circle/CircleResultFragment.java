package com.ss.android.ugc.aweme.common.circle;

import X.C1061103yg;
import X.C10MF;
import X.C10W6;
import X.C1161270gDS;
import X.C19929112rW;
import X.C205160159n;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bigcard.experiment.MaxTimesClickReduceRecommend;
import com.ss.android.ugc.aweme.bizlogic.discover.newfrienddot.ProfileAddFriendsDotConfigSettings;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS962S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__IndentKt;

/* loaded from: classes33.dex */
public final class CircleResultFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C1161270gDS Companion = new Object() { // from class: X.0gDS
    };
    public LinearLayout resultViews;
    public Map<String, C1061103yg> textViewMap = new LinkedHashMap();
    public final Function2<String, String, Unit> resultListener = new ALambdaS962S0100000_25(this, 7);

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/common/circle/CircleResultFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CircleResultFragment";
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.textViewMap.clear();
        C10MF c10mf = C10MF.LIZ;
        Function2<String, String, Unit> l = this.resultListener;
        synchronized (c10mf) {
            Intrinsics.checkNotNullParameter(l, "l");
            Lazy lazy = CircleManager.LIZ;
            CircleManager.LIZ();
        }
        super.onDestroyView();
    }

    private final void changeHeight() {
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        CoordinatorLayout.LayoutParams layoutParams2;
        BottomSheetBehavior bottomSheetBehavior;
        View view;
        if (getDialog() == null) {
            return;
        }
        int screenHeight = ScreenUtils.getScreenHeight(AppContextManager.INSTANCE.getApplicationContext());
        View view2 = getView();
        CoordinatorLayout.Behavior behavior = null;
        if (view2 != null) {
            parent = view2.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
            if (layoutParams2 != null) {
                behavior = layoutParams2.getBehavior();
            }
        } else {
            layoutParams2 = null;
        }
        if ((behavior instanceof BottomSheetBehavior) && (bottomSheetBehavior = (BottomSheetBehavior) behavior) != null) {
            bottomSheetBehavior.setPeekHeight(screenHeight);
        }
        if (layoutParams2 != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = screenHeight;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        changeHeight();
        this.resultViews = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zk1);
        C10MF c10mf = C10MF.LIZ;
        Function2<String, String, Unit> l = this.resultListener;
        synchronized (c10mf) {
            Intrinsics.checkNotNullParameter(l, "l");
            Lazy lazy = CircleManager.LIZ;
            CircleManager.LIZ();
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2az_res_0x7f0ab830);
        if (textView != null) {
            StringBuilder sb = new StringBuilder("\n            互关数：");
            sb.append(RelationService.INSTANCE.getCurUserDoubleFollowCount());
            sb.append("\n            粉丝数：");
            sb.append(C205160159n.LIZ());
            sb.append("\n            投稿活跃度：");
            Integer numValueOf = null;
            if (ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class)) != null) {
                numValueOf = Integer.valueOf(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().getUserPublishActiveness());
            }
            sb.append(numValueOf);
            sb.append("\n            私信活跃度：");
            PortraitCenterService.LJIIJ.getClass();
            sb.append(C19929112rW.LIZ().getPortraitAsInt("message_chat_activeness", -100));
            sb.append("\n            设备年龄模型：");
            sb.append(C19929112rW.LIZ().LIZJ("m_age_3"));
            sb.append(" \n            当前用户推荐年龄模型: ");
            sb.append(C10W6.LIZJ().recommendAgeStage);
            sb.append("\n        ");
            textView.setText(StringsKt__IndentKt.trimIndent(sb.toString()));
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1xv_res_0x7f0ab582);
        if (textView2 != null) {
            textView2.setText("清空");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 1708));
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2u2_res_0x7f0abb5b);
        if (textView3 != null) {
            textView3.setText("开始解析");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new View.OnClickListener() { // from class: X.0fhs
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1141690fhs.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1141690fhs viewOnClickListenerC1141690fhs, View view2) {
                    String simpleName;
                    viewOnClickListenerC1141690fhs.getClass();
                    C19381510lO.LIZ();
                    C19381210lL.LIZ();
                    C19381310lM.LIZ();
                    MaxTimesClickReduceRecommend.LIZ();
                    ProfileAddFriendsDotConfigSettings.LIZ().LIZIZ();
                    ABManager.getInstance().getBooleanValue(true, "use_numerical_add_friends_dot", 31744, false);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(viewOnClickListenerC1141690fhs.toString());
                            sb2.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.ci.CircleResultFragment$onViewCreated$3$1", "com_ss_android_ugc_aweme_common_circle_CircleResultFragment$onViewCreated$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d2cad, viewGroup);
    }
}
