package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog;

import X.C0HHR;
import X.C0T9N;
import X.C1316900kGT;
import X.C1322220kP3;
import X.C1322230kP4;
import X.C1322580kPd;
import Y.ACListenerS12S0400000_19;
import Y.ACListenerS56S0100000_19;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.util.FastTimeManagerRemindHelper;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.utils.TimeManagerDialogUtils;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.view.TimeManagerSlider;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform;
import com.ss.android.ugc.aweme.feed.services.ICommonFeedService;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import java.util.concurrent.Callable;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class DayTimeManagerDialogFragment extends BaseTimeManagerDialogFragment {
    public static final C1322230kP4 Companion = new C1322230kP4();
    public boolean isNight;
    public String enterFrom = "";
    public String registryId = "";

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.BaseTimeManagerDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/antiaddiction/ui/fasttimemanager/dialog/DayTimeManagerDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.BaseTimeManagerDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "DayTimeManagerDialogFragment";
    }

    public final String getRegistryId() {
        return this.registryId;
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.BaseTimeManagerDialogFragment
    public void onBackKeyPressed() {
        dismissWithMob("back");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        AntiAddictionNoticeComponent antiAddictionNoticeComponent = AntiAddictionNoticeComponent.a;
        Platform.LIZ.getClass();
        RemindEvent remindEvent = new RemindEvent(System.currentTimeMillis(), "", "", "", 10, 0, 0L, 0L, "", -1, null, MapsKt__MapsKt.emptyMap());
        antiAddictionNoticeComponent.getClass();
        AntiAddictionNoticeComponent.i.LJFF(remindEvent);
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.BaseTimeManagerDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.v9__res_0x7f0a9185)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, new ACListenerS56S0100000_19(this, 48));
        }
    }

    public final void setRegistryId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.registryId = str;
    }

    private final void initView(View view) {
        String str;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fpb);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS56S0100000_19(this, 46));
            C0HHR.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new C0T9N() { // from class: X.0X5z
                @Override // X.C0T9N
                public final void LIZ(View view2, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(info, "info");
                    info.setClassName(Button.class.getName());
                }
            });
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fpc);
        if (textView != null) {
            textView.setText("取消");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS56S0100000_19(this, 47));
        }
        C1322220kP3 c1322220kP3LIZIZ = TimeManagerDialogUtils.LIZ.LIZIZ(getContext(), this.isNight);
        TimeManagerSlider timeManagerSlider = (TimeManagerSlider) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fph);
        if (timeManagerSlider != null) {
            C1322580kPd sliderConfig = c1322220kP3LIZIZ.LIZLLL;
            Intrinsics.checkNotNullParameter(sliderConfig, "sliderConfig");
            timeManagerSlider.a = sliderConfig;
            timeManagerSlider.j = UIUtils.dip2Px(timeManagerSlider.getContext(), 30.0f);
            timeManagerSlider.f = UIUtils.dip2Px(timeManagerSlider.getContext(), 10.0f);
            timeManagerSlider.e = UIUtils.dip2Px(timeManagerSlider.getContext(), 20.0f);
            timeManagerSlider.l = UIUtils.dip2Px(timeManagerSlider.getContext(), 50.0f);
            timeManagerSlider.f9245m = UIUtils.dip2Px(timeManagerSlider.getContext(), 50.0f);
            timeManagerSlider.n = UIUtils.dip2Px(timeManagerSlider.getContext(), 85.0f);
        } else {
            timeManagerSlider = null;
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fpe);
        if (textView2 != null) {
            textView2.setText(c1322220kP3LIZIZ.LIZ);
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fpg);
        if (textView3 != null) {
            textView3.setText(c1322220kP3LIZIZ.LIZIZ);
        }
        DuxButton duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fpd);
        if (duxButton != null) {
            duxButton.setText(c1322220kP3LIZIZ.LIZJ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS12S0400000_19(timeManagerSlider, c1322220kP3LIZIZ, duxButton, this, 1));
        }
        if (this.isNight) {
            str = "2";
        } else {
            str = ProfileManager.VERSION;
        }
        BaseTimeManagerDialogFragment.reportDialogShowEvent$default(this, str, this.enterFrom, null, 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
    }

    public final void setRemindConfig(final int i, final C1322580kPd c1322580kPd, final Context context) {
        if (i >= 0 && i < c1322580kPd.LIZ.size()) {
            final int i2 = c1322580kPd.LIZ.get(i).LJ;
            Task.callInBackground(new Callable() { // from class: com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.DayTimeManagerDialogFragment.setRemindConfig.1
                /* JADX WARN: Removed duplicated region for block: B:11:0x0049  */
                @Override // java.util.concurrent.Callable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object call() {
                    /*
                        r7 = this;
                        com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.DayTimeManagerDialogFragment r0 = com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.DayTimeManagerDialogFragment.this
                        boolean r0 = r0.isNight
                        if (r0 == 0) goto L4c
                        int r6 = r2
                        com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.utils.TimeManagerDialogUtils r0 = com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.utils.TimeManagerDialogUtils.LIZ
                        int r3 = r3
                        if (r3 < 0) goto L49
                        kotlin.Lazy r2 = com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.utils.TimeManagerDialogUtils.LJII
                        java.lang.Object r0 = r2.getValue()
                        java.util.List r0 = (java.util.List) r0
                        int r0 = r0.size()
                        if (r3 >= r0) goto L49
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.Object r0 = r2.getValue()
                        java.util.List r0 = (java.util.List) r0
                        java.lang.Object r0 = r0.get(r3)
                        java.lang.String r0 = (java.lang.String) r0
                        r1.append(r0)
                        java.lang.String r0 = "将提醒你睡觉"
                        r1.append(r0)
                        java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    L38:
                        android.content.Context r4 = r4
                        kotlin.jvm.internal.ALambdaS172S0101000_28 r3 = new kotlin.jvm.internal.ALambdaS172S0101000_28
                        com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.DayTimeManagerDialogFragment r2 = com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.DayTimeManagerDialogFragment.this
                        int r1 = r2
                        r0 = 0
                        r3.<init>(r2, r1, r0)
                        io.reactivex.disposables.Disposable r0 = com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.util.FastTimeManagerRemindHelper.LJ(r6, r4, r5, r3)
                        return r0
                    L49:
                        java.lang.String r5 = ""
                        goto L38
                    L4c:
                        java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                        X.0kPd r0 = r5
                        java.util.List<X.0kP9> r1 = r0.LIZ
                        int r0 = r3
                        java.lang.Object r0 = r1.get(r0)
                        X.0kP9 r0 = (X.C1322280kP9) r0
                        java.lang.String r0 = r0.LIZJ
                        r2.append(r0)
                        java.lang.String r0 = "将提醒你休息"
                        r2.append(r0)
                        java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                        int r4 = r2
                        android.content.Context r3 = r4
                        kotlin.jvm.internal.ALambdaS172S0101000_28 r2 = new kotlin.jvm.internal.ALambdaS172S0101000_28
                        com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.DayTimeManagerDialogFragment r1 = com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.DayTimeManagerDialogFragment.this
                        r0 = 1
                        r2.<init>(r1, r4, r0)
                        com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.util.FastTimeManagerRemindHelper.LJIIIIZZ(r4, r3, r5, r2)
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.DayTimeManagerDialogFragment.AnonymousClass1.call():java.lang.Object");
                }
            });
        } else {
            FastTimeManagerRemindHelper.LIZ(context, this.isNight);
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
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0a46, viewGroup, false);
    }
}
