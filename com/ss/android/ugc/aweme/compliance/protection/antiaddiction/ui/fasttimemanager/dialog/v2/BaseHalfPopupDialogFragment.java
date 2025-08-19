package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2;

import X.C0XNL;
import X.C1316900kGT;
import X.C1322620kPh;
import X.C1322670kPm;
import X.C1322690kPo;
import X.C1322700kPp;
import X.C1322710kPq;
import X.C2310231FOg;
import X.C856560XcB;
import X.C959510ay2;
import Y.ACListenerS56S0100000_19;
import android.app.Dialog;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.android.material.button.MaterialButton;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.compliance.protection.CommonFallbackSettings;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.util.FastTimeManagerRemindHelper;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.IconAnimationView;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.BaseTimeManagerDialogFragment;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform;
import com.ss.android.ugc.aweme.feed.services.ICommonFeedService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.popview.pizza.PopViewClickType;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS172S0101000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public abstract class BaseHalfPopupDialogFragment extends BaseTimeManagerDialogFragment {
    public boolean isNight;
    public String enterFrom = "";
    public String registryId = "";

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.BaseTimeManagerDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/antiaddiction/ui/fasttimemanager/dialog/v2/BaseHalfPopupDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.BaseTimeManagerDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseHalfPopupDialogFragment";
    }

    public abstract void initView(View view);

    public abstract int layoutId();

    public abstract String styleDesc();

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getRegistryId() {
        return this.registryId;
    }

    public final boolean isNight() {
        return this.isNight;
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.BaseTimeManagerDialogFragment
    public void onBackKeyPressed() {
        dismissWithMob("back");
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.BaseTimeManagerDialogFragment
    public boolean supportDragDismiss() {
        return ((C959510ay2) CommonFallbackSettings.LIZIZ.getValue()).LIZ();
    }

    public final void reportClickLink() {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anti_addiction_half_notice_word_link", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", this.enterFrom)), "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2.BaseHalfPopupDialogFragment", "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2.BaseHalfPopupDialogFragment", "reportClickLink", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.BaseTimeManagerDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.v9__res_0x7f0a9185)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, new ACListenerS56S0100000_19(this, 49));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        IconAnimationView iconAnimationView;
        super.onDestroyView();
        AntiAddictionNoticeComponent antiAddictionNoticeComponent = AntiAddictionNoticeComponent.a;
        Platform.LIZ.getClass();
        RemindEvent remindEvent = new RemindEvent(System.currentTimeMillis(), "", "", "", 10, 0, 0L, 0L, "", -1, null, MapsKt__MapsKt.emptyMap());
        antiAddictionNoticeComponent.getClass();
        AntiAddictionNoticeComponent.i.LJFF(remindEvent);
        View view = getView();
        if (view != null && (iconAnimationView = (IconAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iq__res_0x7f0a3c3c)) != null) {
            iconAnimationView.LIZIZ();
            iconAnimationView.h = true;
        }
    }

    public final void setNight(boolean z) {
        this.isNight = z;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void setRegistryId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.registryId = str;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
        if (this.isNight) {
            str = "2";
        } else {
            str = ProfileManager.VERSION;
        }
        reportDialogShowEvent(str, this.enterFrom, styleDesc());
    }

    public final void updateIconView(View root, C1322620kPh iconViewModel) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(iconViewModel, "iconViewModel");
        ((IconAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.iq__res_0x7f0a3c3c)).setData(new C2310231FOg(iconViewModel.LIZ, iconViewModel.LIZIZ, iconViewModel.LIZJ, iconViewModel.LIZLLL, iconViewModel.LJ, iconViewModel.LJFF));
    }

    public final void updateLink(View root, C1322710kPq linkModel) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(linkModel, "linkModel");
        final TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.owy);
        textView.setText(linkModel.LIZ);
        final String str = linkModel.LIZIZ;
        if (str.length() > 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: X.0VX5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, C0VX5.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(C0VX5 c0vx5, View view) {
                    String simpleName;
                    SmartRouter.buildRoute(textView.getContext(), str).open();
                    this.reportClickLink();
                    C856560XcB c856560XcB = C856560XcB.LIZIZ;
                    c856560XcB.LIZIZ(this.getRegistryId(), PopViewClickType.OTHER);
                    c856560XcB.LIZ(this.getRegistryId(), PopViewCloseType.CLOSE_AFTER_CLICK_BTN);
                    c856560XcB.LIZJ(this.getRegistryId());
                    this.dismiss();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(c0vx5.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.fas4.di.v2.BaseHalfPopupDialogFragment$updateLink$1$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_fasttimemanager_dialog_v2_BaseHalfPopupDialogFragment$updateLink$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        String string;
        C1316900kGT c1316900kGTLJIJ;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ICommonFeedService iCommonFeedServiceLJJJ = CommonFeedServiceImpl.LJJJ();
        String str2 = "";
        if (iCommonFeedServiceLJJJ == null || (c1316900kGTLJIJ = iCommonFeedServiceLJJJ.LJIJ()) == null || (str = c1316900kGTLJIJ.LIZLLL) == null) {
            str = "";
        }
        this.enterFrom = str;
        boolean zLIZJ = FastTimeManagerRemindHelper.LIZJ(10);
        Bundle arguments = getArguments();
        if (arguments != null) {
            zLIZJ = arguments.getBoolean("TIME_MANAGER_IS_NIGHT", zLIZJ);
        }
        this.isNight = zLIZJ;
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (string = arguments2.getString("TIME_MANAGER_REGISTRY_ID")) != null) {
            str2 = string;
        }
        this.registryId = str2;
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, layoutId(), viewGroup, false);
    }

    public final void updateButton(View root, C1322670kPm buttonModel, final Function0<Integer> currentOptionValue) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(buttonModel, "buttonModel");
        Intrinsics.checkNotNullParameter(currentOptionValue, "currentOptionValue");
        MaterialButton materialButton = (MaterialButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.c18);
        materialButton.setText(buttonModel.LIZ);
        materialButton.setTextColor(buttonModel.LIZIZ);
        materialButton.setBackgroundTintList(ColorStateList.valueOf(buttonModel.LIZJ));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(materialButton, new ACListenerS56S0100000_19(this, 50));
        final DuxButton duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.c_d);
        duxButton.setText(buttonModel.LIZLLL);
        duxButton.setTextColor(buttonModel.LJ);
        duxButton.setBackgroundTintList(ColorStateList.valueOf(buttonModel.LJFF));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2.BaseHalfPopupDialogFragment$updateButton$2$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, BaseHalfPopupDialogFragment$updateButton$2$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(BaseHalfPopupDialogFragment$updateButton$2$1 baseHalfPopupDialogFragment$updateButton$2$1, View view) {
                String simpleName;
                baseHalfPopupDialogFragment$updateButton$2$1.getClass();
                final Function0<Integer> function0 = currentOptionValue;
                final BaseHalfPopupDialogFragment baseHalfPopupDialogFragment = this;
                final DuxButton duxButton2 = duxButton;
                Task.callInBackground(new Callable() { // from class: com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2.BaseHalfPopupDialogFragment$updateButton$2$1.1
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        int iIntValue = function0.invoke().intValue();
                        float[] fArr = HalfPopupStyleModelUtils.LIZ;
                        C1322700kPp c1322700kPpLIZIZ = HalfPopupStyleModelUtils.LIZIZ(iIntValue, baseHalfPopupDialogFragment.isNight());
                        if (baseHalfPopupDialogFragment.isNight()) {
                            return FastTimeManagerRemindHelper.LJ(iIntValue, duxButton2.getContext(), c1322700kPpLIZIZ.LIZLLL, new ALambdaS172S0101000_28(baseHalfPopupDialogFragment, iIntValue, 2));
                        }
                        FastTimeManagerRemindHelper.LJIIIIZZ(iIntValue, duxButton2.getContext(), c1322700kPpLIZIZ.LIZLLL, new ALambdaS172S0101000_28(baseHalfPopupDialogFragment, iIntValue, 3));
                        return Unit.INSTANCE;
                    }
                });
                C856560XcB c856560XcB = C856560XcB.LIZIZ;
                c856560XcB.LIZIZ(this.getRegistryId(), PopViewClickType.ACCEPT);
                c856560XcB.LIZ(this.getRegistryId(), PopViewCloseType.CLOSE_AFTER_CLICK_BTN);
                c856560XcB.LIZJ(this.getRegistryId());
                this.dismiss();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(baseHalfPopupDialogFragment$updateButton$2$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.fas4.di.v2.BaseHalfPopupDialogFragment$updateButton$2$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_fasttimemanager_dialog_v2_BaseHalfPopupDialogFragment$updateButton$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public final void updateTitle(View root, C1322690kPo titleModel, int i) {
        String strRelease;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(titleModel, "titleModel");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.una);
        textView.setText(titleModel.LIZ);
        textView.setTextColor(titleModel.LIZIZ);
        String strReplace$default = titleModel.LIZJ;
        if (StringsKt__StringsKt.contains$default((CharSequence) strReplace$default, (CharSequence) "{}", false, 2, (Object) null)) {
            float[] fArr = HalfPopupStyleModelUtils.LIZ;
            C1322700kPp c1322700kPpLIZIZ = HalfPopupStyleModelUtils.LIZIZ(i, this.isNight);
            if (this.isNight) {
                strRelease = c1322700kPpLIZIZ.LIZIZ;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c1322700kPpLIZIZ.LIZIZ);
                sb.append(c1322700kPpLIZIZ.LIZJ);
                strRelease = StringBuilderCache.release(sb);
            }
            strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, "{}", strRelease, false, 4, (Object) null);
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.xk7);
        textView2.setText(strReplace$default);
        textView2.setTextColor(titleModel.LIZLLL);
    }
}
