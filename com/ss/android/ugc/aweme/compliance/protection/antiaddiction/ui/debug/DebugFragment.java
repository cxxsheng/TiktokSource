package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.debug;

import X.C08X2;
import X.C0XNL;
import X.C1316050kF6;
import X.C1316590kFy;
import X.C1316930kGW;
import X.C1317390kHG;
import X.C1317440kHL;
import X.C1317500kHR;
import X.C1317600kHb;
import X.C1317660kHh;
import X.C1318460kIz;
import X.C13297052e;
import X.C1CRI;
import X.C2002107m4;
import X.C903410ZPk;
import X.C967250bAW;
import X.InterfaceC1317430kHK;
import X.InterfaceC2137908Ja;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS65S0100000_28;
import Y.AConsumerS92S0100000_4;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.model.TimingCloseType;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.util.FastTimeManagerRemindHelper;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.debug.DebugActivity;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.debug.DebugFragment;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.UsageStatisticPersistence;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.TimingCloseManager;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.countdown.task.state.CountDownCancelToken;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.UserAgeStageByRecommend;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class DebugFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C13297052e Companion = new Object() { // from class: X.052e
    };
    public static boolean MOCK_RELIEVE_VIDEO;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/antiaddiction/ui/debug/DebugFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "DebugFragment";
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final void addConfigInformation() {
        Set<Long> periodRangesSet;
        AntiAddictionNoticeComponent.a.getClass();
        InterfaceC1317430kHK interfaceC1317430kHKLIZJ = AntiAddictionNoticeComponent.i.LIZJ();
        C1317600kHb c1317600kHb = AntiAddictionNoticeComponent.i.LIZLLL;
        c1317600kHb.LIZ();
        C1317660kHh c1317660kHh = c1317600kHb.LJJIIZI;
        if (c1317660kHh == null || (periodRangesSet = c1317660kHh.LIZIZ()) == null) {
            periodRangesSet = SetsKt__SetsKt.emptySet();
        }
        Intrinsics.checkNotNullParameter(periodRangesSet, "periodRangesSet");
        C1318460kIz<Long, C1317500kHR> c1318460kIzLJ = AntiAddictionNoticeComponent.h.LJ(periodRangesSet, false);
        addCategory("阈值 Toast", null, null);
        addInformationView(SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.flatMapIterable(interfaceC1317430kHKLIZJ.LIZLLL(), new ALambdaS912S0100000_28(c1318460kIzLJ, (C1318460kIz<Long, C1317500kHR>) 69))));
        addCategory("系统阈值蒙层", null, null);
        addInformationView(SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.flatMapIterable(interfaceC1317430kHKLIZJ.LJI(), new ALambdaS912S0100000_28(c1318460kIzLJ, (C1318460kIz<Long, C1317500kHR>) 70))));
        addCategory("阻断蒙层", null, null);
        addInformationView(SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.flatMapIterable(interfaceC1317430kHKLIZJ.LIZIZ(), new ALambdaS912S0100000_28(c1318460kIzLJ, (C1318460kIz<Long, C1317500kHR>) 71))));
        addCategory("动态提醒Push", null, null);
        C903410ZPk c903410ZPkLJ = interfaceC1317430kHKLIZJ.LJ();
        if (c903410ZPkLJ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("倍率: ");
            sb.append(c903410ZPkLJ.LIZ);
            sb.append("/使用时长: [");
            sb.append(c903410ZPkLJ.LIZIZ);
            sb.append(']');
            addInformationView(CollectionsKt__CollectionsJVMKt.listOf(StringBuilderCache.release(sb)));
        }
        addCategory("夜间提醒Push", null, null);
        C1317440kHL c1317440kHLLJFF = interfaceC1317430kHKLIZJ.LJFF();
        if (c1317440kHLLJFF != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("提醒区间: ");
            String str = String.format("%08d", Arrays.copyOf(new Object[]{Integer.valueOf(c1317440kHLLJFF.LIZ)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb2.append(str);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("使用时长: ");
            sb3.append(c1317440kHLLJFF.LIZIZ);
            sb3.append("分钟, 间隔");
            sb3.append(c1317440kHLLJFF.LIZJ);
            sb3.append("分钟");
            addInformationView(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{StringBuilderCache.release(sb2), StringBuilderCache.release(sb3)}));
        }
        addCategory("天级别半弹窗", null, null);
        addInformationView(SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.flatMapIterable(interfaceC1317430kHKLIZJ.LIZ(), new ALambdaS912S0100000_28(c1318460kIzLJ, (C1318460kIz<Long, C1317500kHR>) 72))));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120705);
    }

    private final void addInformationView(Collection<String> collection) {
        for (String str : collection) {
            ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id.function_container);
            CommonItemView commonItemView = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
            commonItemView.setRightText(str);
            viewGroup.addView(commonItemView);
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0kHO
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4) {
                    if (keyEvent.getAction() == 1) {
                        this.a.dismiss();
                    }
                    return true;
                }
                return false;
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setSoftInputMode(16);
        }
        Window window2 = dialogOnCreateDialog.getWindow();
        if (window2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, Integer.MIN_VALUE);
            window2.setStatusBarColor(0);
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        String str2;
        String str3;
        C1316590kFy c1316590kFyLIZ;
        long jLJ;
        Integer numValueOf;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        C1CRI.LIZ(commonItemView, "KEY_REST_MASK_INTERVAL", "mock自主设置休息提醒时间到2分钟");
        viewGroup.addView(commonItemView);
        ViewGroup viewGroup2 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView2 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView2.setLeftText("调试二级页");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView2, new View.OnClickListener() { // from class: X.04m5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1237804m5.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1237804m5 viewOnClickListenerC1237804m5, View view2) {
                viewOnClickListenerC1237804m5.getClass();
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(view2.getContext(), new Intent(view2.getContext(), (Class<?>) DebugActivity.class));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC1237804m5.toString() + ',' + view2.getClass().getSimpleName() + ',' + v2.LIZ());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.deb.DebugFragment$onViewCreated$2$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_debug_DebugFragment$onViewCreated$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        viewGroup2.addView(commonItemView2);
        ViewGroup viewGroup3 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView3 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView3.setLeftText("打印倒计时任务信息");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView3, new View.OnClickListener() { // from class: X.08X7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, C08X7.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(C08X7 c08x7, View view2) {
                String simpleName;
                c08x7.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("倒计时任务信息: ");
                TimingCloseManager.LIZ.getClass();
                sb.append(TimingCloseManager.LIZIZ());
                C1318880kJf.LIZ(StringBuilderCache.release(sb));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(c08x7.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.deb.DebugFragment$onViewCreated$3$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_debug_DebugFragment$onViewCreated$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        viewGroup3.addView(commonItemView3);
        ViewGroup viewGroup4 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView4 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView4.setLeftText("展示定时关闭弹窗");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView4, new ACListenerS40S0100000_2(this, 1722));
        viewGroup4.addView(commonItemView4);
        ViewGroup viewGroup5 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView5 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView5.setLeftText("打印定时关闭避让时间");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView5, new View.OnClickListener() { // from class: X.08X6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, C08X6.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(C08X6 c08x6, View view2) {
                String simpleName;
                c08x6.getClass();
                AntiAddictionNoticeComponent antiAddictionNoticeComponent = AntiAddictionNoticeComponent.a;
                RemindEvent remindEvent = new RemindEvent(0L, "", "", "", 15, 0, 0L, 0L, "", -1, null, MapsKt__MapsKt.emptyMap());
                antiAddictionNoticeComponent.getClass();
                long jLIZ = AntiAddictionNoticeComponent.LIZ(remindEvent) / 1000;
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("定时关闭 避让时间 ");
                sb.append(jLIZ);
                sb.append(" 秒");
                DuxToast.showText(applicationContext, StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("避让时间 ");
                sb2.append(jLIZ);
                sb2.append(" 秒");
                C1318880kJf.LIZ(StringBuilderCache.release(sb2));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(System.currentTimeMillis());
                        sb3.append(",2,");
                        sb3.append(c08x6.toString());
                        sb3.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb3.append(simpleName);
                        sb3.append(',');
                        sb3.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb3.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.deb.DebugFragment$onViewCreated$5$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_debug_DebugFragment$onViewCreated$5$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        viewGroup5.addView(commonItemView5);
        ViewGroup viewGroup6 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView6 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView6.setLeftText("开始倒计时 10秒");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView6, new View.OnClickListener() { // from class: X.08X9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, C08X9.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(C08X9 c08x9, View view2) {
                String simpleName;
                c08x9.getClass();
                TimingCloseManager.LIZ.LIZJ(10L, TimingCloseType.CUSTOM_TIME, "");
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c08x9.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.deb.DebugFragment$onViewCreated$6$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_debug_DebugFragment$onViewCreated$6$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        viewGroup6.addView(commonItemView6);
        ViewGroup viewGroup7 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView7 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView7.setLeftText("取消倒计时");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView7, new View.OnClickListener() { // from class: X.08X8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, C08X8.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(C08X8 c08x8, View view2) {
                String simpleName;
                c08x8.getClass();
                TimingCloseManager.LIZ.LIZ(CountDownCancelToken.DEBUG_CANCEL);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c08x8.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.deb.DebugFragment$onViewCreated$7$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_debug_DebugFragment$onViewCreated$7$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        viewGroup7.addView(commonItemView7);
        ViewGroup viewGroup8 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView8 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView8.setLeftText("青模中间页年龄选择面板使用本地时间");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView8, new View.OnClickListener() { // from class: X.04kn
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1229804kn.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1229804kn viewOnClickListenerC1229804kn, View view2) {
                String simpleName;
                viewOnClickListenerC1229804kn.getClass();
                C1106210eme.LIZ = false;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1229804kn.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.deb.DebugFragment$onViewCreated$8$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_debug_DebugFragment$onViewCreated$8$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        viewGroup8.addView(commonItemView8);
        ViewGroup viewGroup9 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView9 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView9.setLeftText("同步防沉迷设置");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView9, new View.OnClickListener() { // from class: X.058d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC13452058d.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC13452058d viewOnClickListenerC13452058d, View view2) {
                viewOnClickListenerC13452058d.getClass();
                String simpleName = null;
                C1293950jfS.LIZ("manual", null, null, false);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC13452058d.toString());
                        sb.append(',');
                        if (view2 != null) {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.deb.DebugFragment$onViewCreated$9$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_debug_DebugFragment$onViewCreated$9$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        viewGroup9.addView(commonItemView9);
        ViewGroup viewGroup10 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView10 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView10.setLeftText("关闭时间锁");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView10, new View.OnClickListener() { // from class: X.0Bjq
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC300750Bjq.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC300750Bjq viewOnClickListenerC300750Bjq, View view2) {
                String simpleName;
                viewOnClickListenerC300750Bjq.getClass();
                C1440650nU4 c1440650nU4 = new C1440650nU4();
                c1440650nU4.LIZIZ("duration", 0);
                c1440650nU4.LIZLLL("operation", "change_time_lock_status");
                c1440650nU4.LIZLLL("enter_from", "time_management");
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("//modify_timelock?");
                sb.append(c1440650nU4.LJ());
                SmartRouter.buildRoute(currentActivity, StringBuilderCache.release(sb)).open();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(viewOnClickListenerC300750Bjq.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.deb.DebugFragment$onViewCreated$10$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_debug_DebugFragment$onViewCreated$10$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        viewGroup10.addView(commonItemView10);
        ViewGroup viewGroup11 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView11 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView11.setLeftText("开启时间锁");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView11, new View.OnClickListener() { // from class: X.0Bjr
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC300760Bjr.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC300760Bjr viewOnClickListenerC300760Bjr, View view2) {
                String simpleName;
                viewOnClickListenerC300760Bjr.getClass();
                C1440650nU4 c1440650nU4 = new C1440650nU4();
                c1440650nU4.LIZIZ("duration", 120);
                c1440650nU4.LIZLLL("operation", "change_time_lock_status");
                c1440650nU4.LIZLLL("enter_from", "time_management");
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("//modify_timelock?");
                sb.append(c1440650nU4.LJ());
                SmartRouter.buildRoute(currentActivity, StringBuilderCache.release(sb)).open();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(viewOnClickListenerC300760Bjr.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.deb.DebugFragment$onViewCreated$11$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_debug_DebugFragment$onViewCreated$11$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        viewGroup11.addView(commonItemView11);
        ViewGroup viewGroup12 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView12 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView12.setLeftText("修改时间锁密码");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView12, new View.OnClickListener() { // from class: X.0Bjs
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC300770Bjs.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC300770Bjs viewOnClickListenerC300770Bjs, View view2) {
                String simpleName;
                viewOnClickListenerC300770Bjs.getClass();
                C1440650nU4 c1440650nU4 = new C1440650nU4();
                c1440650nU4.LIZIZ("duration", 0);
                c1440650nU4.LIZLLL("operation", "change_time_lock_password");
                c1440650nU4.LIZLLL("enter_from", "time_management");
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("//modify_timelock?");
                sb.append(c1440650nU4.LJ());
                SmartRouter.buildRoute(currentActivity, StringBuilderCache.release(sb)).open();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(viewOnClickListenerC300770Bjs.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.deb.DebugFragment$onViewCreated$12$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_debug_DebugFragment$onViewCreated$12$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        viewGroup12.addView(commonItemView12);
        ViewGroup viewGroup13 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView13 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView13.setLeftText("Mock 强插日常防沉迷视频标记");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView13, new View.OnClickListener() { // from class: X.052d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC13296052d.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC13296052d viewOnClickListenerC13296052d, View view2) {
                String simpleName;
                viewOnClickListenerC13296052d.getClass();
                DebugFragment.Companion.getClass();
                DebugFragment.MOCK_RELIEVE_VIDEO = true;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC13296052d.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.deb.DebugFragment$onViewCreated$13$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_debug_DebugFragment$onViewCreated$13$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        viewGroup13.addView(commonItemView13);
        ViewGroup viewGroup14 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView14 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView14.setLeftText("清除提醒展示记录");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView14, new View.OnClickListener() { // from class: X.0BDC
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, C0BDC.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(C0BDC c0bdc, View view2) {
                String simpleName;
                c0bdc.getClass();
                C1317600kHb.LJJJJIZL.getClass();
                C1317600kHb.LJJJJJ.clear();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c0bdc.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.deb.DebugFragment$onViewCreated$14$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_debug_DebugFragment$onViewCreated$14$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        viewGroup14.addView(commonItemView14);
        ViewGroup viewGroup15 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView15 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView15.setLeftText("Mock 避让限制为 1 分钟");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView15, new View.OnClickListener() { // from class: X.050D
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, C050D.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(C050D c050d, View view2) {
                String simpleName;
                c050d.getClass();
                C1317620kHd.LIZ = true;
                C1317610kHc.LIZJ = true;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c050d.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.deb.DebugFragment$onViewCreated$15$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_debug_DebugFragment$onViewCreated$15$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        viewGroup15.addView(commonItemView15);
        ViewGroup viewGroup16 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView16 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView16.setLeftText("自主休息提醒：以一当十");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView16, new View.OnClickListener() { // from class: X.04gT
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1203004gT.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1203004gT viewOnClickListenerC1203004gT, View view2) {
                String simpleName;
                viewOnClickListenerC1203004gT.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1203004gT.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.deb.DebugFragment$onViewCreated$16$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_debug_DebugFragment$onViewCreated$16$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        viewGroup16.addView(commonItemView16);
        ViewGroup viewGroup17 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView17 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView17.setLeftText("现在是");
        if (C1316930kGW.LIZLLL(new Date())) {
            str = "工作日";
        } else {
            str = "休息日";
        }
        C1316050kF6 c1316050kF6LIZ = C1316050kF6.LIZ();
        Platform.LIZ.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        c1316050kF6LIZ.getClass();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(jCurrentTimeMillis);
        int i = calendar.get(11);
        if ((i == 5 && calendar.get(12) == 0) || i >= c1316050kF6LIZ.LIZ || i < 5) {
            str2 = "夜晚";
        } else {
            str2 = "白天";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('/');
        sb.append(str2);
        commonItemView17.setRightText(StringBuilderCache.release(sb));
        viewGroup17.addView(commonItemView17);
        int i2 = AccountProxyService.userService().getCurUser().recommendAgeStage;
        ViewGroup viewGroup18 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView18 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView18.setLeftText("用户分类");
        StringBuilder sb2 = StringBuilderCache.get();
        UserAgeStageByRecommend.Companion.getClass();
        if (UserAgeStageByRecommend.Companion.LIZ(i2)) {
            str3 = "成年人";
        } else if (i2 == 1) {
            str3 = "14岁以下未成年人";
        } else if (i2 == 6) {
            str3 = "14-18岁未成年人";
        } else if (i2 == 7) {
            str3 = "老年人";
        } else {
            str3 = "未知";
        }
        sb2.append(str3);
        sb2.append('(');
        sb2.append(i2);
        sb2.append(')');
        commonItemView18.setRightText(StringBuilderCache.release(sb2));
        viewGroup18.addView(commonItemView18);
        AntiAddictionNoticeComponent.a.getClass();
        C1316590kFy c1316590kFy = AntiAddictionNoticeComponent.h.LIZLLL;
        if (c1316590kFy != null) {
            c1316590kFyLIZ = C1316590kFy.LIZ(c1316590kFy);
        } else {
            c1316590kFyLIZ = null;
        }
        C1317500kHR c1317500kHRLJFF = AntiAddictionNoticeComponent.LJFF();
        ViewGroup viewGroup19 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView19 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView19.setLeftText("疲劳度:");
        String str4 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(C1317390kHG.LIZ(c1317500kHRLJFF))}, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        commonItemView19.setRightText(str4);
        viewGroup19.addView(commonItemView19);
        ViewGroup viewGroup20 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView20 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView20.setLeftText("今日使用时长:");
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if (c1316590kFyLIZ != null) {
            jLJ = c1316590kFyLIZ.LJ();
        } else {
            jLJ = 0;
        }
        long minutes = timeUnit.toMinutes(jLJ);
        long minutes2 = timeUnit.toMinutes(c1317500kHRLJFF.LIZIZ);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(minutes);
        sb3.append('/');
        sb3.append(minutes2);
        sb3.append(" 分钟");
        commonItemView20.setRightText(StringBuilderCache.release(sb3));
        viewGroup20.addView(commonItemView20);
        ViewGroup viewGroup21 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView21 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView21.setLeftText("今日使用时长详情:");
        List<C1316590kFy> list = c1317500kHRLJFF.LIZJ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(TimeUnit.MILLISECONDS.toMinutes(((C1316590kFy) it.next()).LJ())));
        }
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, "/", null, null, 0, null, null, 62, null);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strJoinToString$default);
        sb4.append("(分钟)");
        commonItemView21.setRightText(StringBuilderCache.release(sb4));
        viewGroup21.addView(commonItemView21);
        ViewGroup viewGroup22 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView22 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView22.setLeftText("历史使用时长(分钟/天)");
        viewGroup22.addView(commonItemView22);
        ViewGroup viewGroup23 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView23 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        AntiAddictionNoticeComponent.a.getClass();
        List<C1317500kHR> listLIZIZ = AntiAddictionNoticeComponent.h.LIZIZ(5);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
        Iterator<T> it2 = listLIZIZ.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Long.valueOf(TimeUnit.MILLISECONDS.toMinutes(((C1317500kHR) it2.next()).LIZIZ)));
        }
        commonItemView23.setRightText(CollectionsKt___CollectionsKt.joinToString$default(arrayList2, "/", null, null, 0, null, null, 62, null));
        viewGroup23.addView(commonItemView23);
        ViewGroup viewGroup24 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView24 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView24.setLeftText("设置 Feed 系统休息提醒");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView24, new View.OnClickListener() { // from class: X.05Bu
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1354705Bu.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1354705Bu viewOnClickListenerC1354705Bu, View view2) {
                String simpleName;
                viewOnClickListenerC1354705Bu.getClass();
                AntiAddictionNoticeComponent.a.getClass();
                AntiAddictionNoticeComponent.LJ(2);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(System.currentTimeMillis());
                        sb5.append(",2,");
                        sb5.append(viewOnClickListenerC1354705Bu.toString());
                        sb5.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb5.append(simpleName);
                        sb5.append(',');
                        sb5.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb5.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.deb.DebugFragment$onViewCreated$24$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_debug_DebugFragment$onViewCreated$24$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        viewGroup24.addView(commonItemView24);
        ViewGroup viewGroup25 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView25 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView25.setLeftText("设置 Feed 系统阻断提醒");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView25, new View.OnClickListener() { // from class: X.05Bv
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1354805Bv.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1354805Bv viewOnClickListenerC1354805Bv, View view2) {
                String simpleName;
                viewOnClickListenerC1354805Bv.getClass();
                AntiAddictionNoticeComponent.a.getClass();
                AntiAddictionNoticeComponent.LJ(3);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(System.currentTimeMillis());
                        sb5.append(",2,");
                        sb5.append(viewOnClickListenerC1354805Bv.toString());
                        sb5.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb5.append(simpleName);
                        sb5.append(',');
                        sb5.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb5.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.deb.DebugFragment$onViewCreated$25$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_debug_DebugFragment$onViewCreated$25$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        viewGroup25.addView(commonItemView25);
        ViewGroup viewGroup26 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView26 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView26.setLeftText("设置 Feed 用户休息提醒");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView26, new View.OnClickListener() { // from class: X.05Bw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1354905Bw.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1354905Bw viewOnClickListenerC1354905Bw, View view2) {
                String simpleName;
                viewOnClickListenerC1354905Bw.getClass();
                AntiAddictionNoticeComponent.a.getClass();
                AntiAddictionNoticeComponent.LJ(4);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(System.currentTimeMillis());
                        sb5.append(",2,");
                        sb5.append(viewOnClickListenerC1354905Bw.toString());
                        sb5.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb5.append(simpleName);
                        sb5.append(',');
                        sb5.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb5.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.deb.DebugFragment$onViewCreated$26$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_debug_DebugFragment$onViewCreated$26$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        viewGroup26.addView(commonItemView26);
        ViewGroup viewGroup27 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView27 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView27.setLeftText("设置 Feed 用户睡觉提醒");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView27, new View.OnClickListener() { // from class: X.05Bx
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1355005Bx.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1355005Bx viewOnClickListenerC1355005Bx, View view2) {
                String simpleName;
                viewOnClickListenerC1355005Bx.getClass();
                AntiAddictionNoticeComponent.a.getClass();
                AntiAddictionNoticeComponent.LJ(5);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(System.currentTimeMillis());
                        sb5.append(",2,");
                        sb5.append(viewOnClickListenerC1355005Bx.toString());
                        sb5.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb5.append(simpleName);
                        sb5.append(',');
                        sb5.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb5.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.deb.DebugFragment$onViewCreated$27$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_debug_DebugFragment$onViewCreated$27$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        viewGroup27.addView(commonItemView27);
        ViewGroup viewGroup28 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView28 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView28.setLeftText("通知栏提醒");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView28, new ACListenerS65S0100000_28(this, 17));
        viewGroup28.addView(commonItemView28);
        ViewGroup viewGroup29 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView29 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView29.setLeftText("日级别时间管理 Dialog 白天");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView29, new ACListenerS40S0100000_2(this, 1725));
        viewGroup29.addView(commonItemView29);
        ViewGroup viewGroup30 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView30 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView30.setLeftText("日级别时间管理 Dialog 夜晚");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView30, new ACListenerS40S0100000_2(this, 1726));
        viewGroup30.addView(commonItemView30);
        ViewGroup viewGroup31 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView31 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView31.setLeftText("日级别时间管理 Dialog 当前时间");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView31, new ACListenerS40S0100000_2(this, 1727));
        viewGroup31.addView(commonItemView31);
        ViewGroup viewGroup32 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView32 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView32.setLeftText("推荐页每刷均触发防沉迷弹窗展示");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView32, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.debug.DebugFragment$onViewCreated$32$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, DebugFragment$onViewCreated$32$1.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(DebugFragment$onViewCreated$32$1 debugFragment$onViewCreated$32$1, View view2) {
                ComponentActivity componentActivity;
                debugFragment$onViewCreated$32$1.getClass();
                String simpleName = null;
                if ((AppMonitor.INSTANCE.getCurrentActivity() instanceof FragmentActivity) && AccountProxyService.userService().isLogin()) {
                    C08X2 c08x2 = new InterfaceC2137908Ja() { // from class: X.08X2
                        @Override // X.InterfaceC2137908Ja
                        public final void Uj(Aweme aweme) {
                            FastTimeManagerRemindHelper.LJFF();
                        }
                    };
                    Activity[] activityStack = ActivityStack.getActivityStack();
                    Intrinsics.checkNotNull(activityStack);
                    for (Activity activity : activityStack) {
                        if ((activity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) activity) != null) {
                            C2002107m4.Yk1((FragmentActivity) activity, componentActivity, c08x2);
                        }
                    }
                    AppMonitor.INSTANCE.getActivityCreatedOb().observeOn(AndroidSchedulers.mainThread()).forEach(new AConsumerS92S0100000_4((Function1) new ALambdaS888S0100000_4((InterfaceC2137908Ja) c08x2, 167), 10));
                    debugFragment$onViewCreated$32$1.a.dismiss();
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(System.currentTimeMillis());
                        sb5.append(",2,");
                        sb5.append(debugFragment$onViewCreated$32$1.toString());
                        sb5.append(',');
                        if (view2 != null) {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb5.append(simpleName);
                        sb5.append(',');
                        sb5.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb5.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.deb.DebugFragment$onViewCreated$32$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_debug_DebugFragment$onViewCreated$32$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        viewGroup32.addView(commonItemView32);
        ViewGroup viewGroup33 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView33 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView33.setLeftText("u14强制绑定监护人界面");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView33, new ACListenerS16S0200000_2(commonItemView33, this, 405));
        viewGroup33.addView(commonItemView33);
        ViewGroup viewGroup34 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView34 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView34.setLeftText("u14强制弹出时间锁蒙层");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView34, new ACListenerS40S0100000_2(this, 1728));
        viewGroup34.addView(commonItemView34);
        ViewGroup viewGroup35 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView35 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView35.setLeftText("官方随机精选提醒视频预览界面");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView35, new View.OnClickListener() { // from class: X.0Bjt
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC300780Bjt.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC300780Bjt viewOnClickListenerC300780Bjt, View view2) {
                String simpleName;
                viewOnClickListenerC300780Bjt.getClass();
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity instanceof FragmentActivity) {
                    if (!AccountProxyService.userService().isLogin()) {
                        DmtToast.makeNeutralToast(currentActivity, "请先登录").show();
                    } else {
                        Map mapLIZ = C1317920kI7.LIZ();
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it3 = ((LinkedHashMap) mapLIZ).entrySet().iterator();
                        while (it3.hasNext()) {
                            CollectionsKt__MutableCollectionsKt.addAll(arrayList3, (Iterable) ((Map.Entry) it3.next()).getValue());
                        }
                        String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null);
                        C1440650nU4 c1440650nU4 = new C1440650nU4();
                        c1440650nU4.LIZLLL("aid_list", strJoinToString$default2);
                        c1440650nU4.LIZLLL("remind_type", "rest");
                        c1440650nU4.LIZLLL("video_type", "official_random");
                        c1440650nU4.LIZIZ("editable", 1);
                        c1440650nU4.LIZLLL("enterFrom", "debug_fragment");
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("//antiaddict/previewvideo?");
                        sb5.append(c1440650nU4.LJ());
                        SmartRouter.buildRoute(currentActivity, StringBuilderCache.release(sb5)).open();
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(System.currentTimeMillis());
                        sb6.append(",2,");
                        sb6.append(viewOnClickListenerC300780Bjt.toString());
                        sb6.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb6.append(simpleName);
                        sb6.append(',');
                        sb6.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb6.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.deb.DebugFragment$onViewCreated$35$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_debug_DebugFragment$onViewCreated$35$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        viewGroup35.addView(commonItemView35);
        ViewGroup viewGroup36 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView36 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView36.setLeftText("官方单提醒视频预览界面");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView36, new View.OnClickListener() { // from class: X.0Bju
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC300790Bju.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC300790Bju viewOnClickListenerC300790Bju, View view2) {
                String simpleName;
                viewOnClickListenerC300790Bju.getClass();
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity instanceof FragmentActivity) {
                    if (!AccountProxyService.userService().isLogin()) {
                        DmtToast.makeNeutralToast(currentActivity, "请先登录").show();
                    } else {
                        Map mapLIZ = C1317920kI7.LIZ();
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it3 = ((LinkedHashMap) mapLIZ).entrySet().iterator();
                        while (it3.hasNext()) {
                            CollectionsKt__MutableCollectionsKt.addAll(arrayList3, (Iterable) ((Map.Entry) it3.next()).getValue());
                        }
                        String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null);
                        C1440650nU4 c1440650nU4 = new C1440650nU4();
                        c1440650nU4.LIZLLL("aid_list", strJoinToString$default2);
                        c1440650nU4.LIZLLL("remind_type", "rest");
                        c1440650nU4.LIZLLL("video_type", "official_single");
                        c1440650nU4.LIZIZ("editable", 1);
                        c1440650nU4.LIZLLL("enterFrom", "debug_fragment");
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("//antiaddict/previewvideo?");
                        sb5.append(c1440650nU4.LJ());
                        SmartRouter.buildRoute(currentActivity, StringBuilderCache.release(sb5)).open();
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(System.currentTimeMillis());
                        sb6.append(",2,");
                        sb6.append(viewOnClickListenerC300790Bju.toString());
                        sb6.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb6.append(simpleName);
                        sb6.append(',');
                        sb6.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb6.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.deb.DebugFragment$onViewCreated$36$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_debug_DebugFragment$onViewCreated$36$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        viewGroup36.addView(commonItemView36);
        ViewGroup viewGroup37 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView37 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView37.setLeftText("用户单提醒视频预览界面");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView37, new View.OnClickListener() { // from class: X.0Bjv
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC300800Bjv.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC300800Bjv viewOnClickListenerC300800Bjv, View view2) {
                String simpleName;
                viewOnClickListenerC300800Bjv.getClass();
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity instanceof FragmentActivity) {
                    if (!AccountProxyService.userService().isLogin()) {
                        DmtToast.makeNeutralToast(currentActivity, "请先登录").show();
                    } else {
                        Map mapLIZ = C1317920kI7.LIZ();
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it3 = ((LinkedHashMap) mapLIZ).entrySet().iterator();
                        while (it3.hasNext()) {
                            CollectionsKt__MutableCollectionsKt.addAll(arrayList3, (Iterable) ((Map.Entry) it3.next()).getValue());
                        }
                        String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null);
                        C1440650nU4 c1440650nU4 = new C1440650nU4();
                        c1440650nU4.LIZLLL("aid_list", strJoinToString$default2);
                        c1440650nU4.LIZLLL("remind_type", "rest");
                        c1440650nU4.LIZLLL("video_type", "user_single");
                        c1440650nU4.LIZIZ("editable", 1);
                        c1440650nU4.LIZLLL("enterFrom", "debug_fragment");
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("//antiaddict/previewvideo?");
                        sb5.append(c1440650nU4.LJ());
                        SmartRouter.buildRoute(currentActivity, StringBuilderCache.release(sb5)).open();
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(System.currentTimeMillis());
                        sb6.append(",2,");
                        sb6.append(viewOnClickListenerC300800Bjv.toString());
                        sb6.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb6.append(simpleName);
                        sb6.append(',');
                        sb6.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb6.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.deb.DebugFragment$onViewCreated$37$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_debug_DebugFragment$onViewCreated$37$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        viewGroup37.addView(commonItemView37);
        ViewGroup viewGroup38 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView38 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView38.setLeftText("加点时间：1小时");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView38, new View.OnClickListener() { // from class: X.0kFj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1316440kFj.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1316440kFj viewOnClickListenerC1316440kFj, View view2) {
                String simpleName;
                viewOnClickListenerC1316440kFj.getClass();
                UsageStatisticPersistence usageStatisticPersistence = new UsageStatisticPersistence(C1316930kGW.LIZJ());
                Platform.LIZ.getClass();
                usageStatisticPersistence.LIZIZ(new C1316590kFy("", System.currentTimeMillis(), TimeUnit.HOURS.toMillis(1L)));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(System.currentTimeMillis());
                        sb5.append(",2,");
                        sb5.append(viewOnClickListenerC1316440kFj.toString());
                        sb5.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb5.append(simpleName);
                        sb5.append(',');
                        sb5.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb5.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.deb.DebugFragment$onViewCreated$38$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_debug_DebugFragment$onViewCreated$38$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        viewGroup38.addView(commonItemView38);
        ViewGroup viewGroup39 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView39 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView39.setLeftText("加点时间：10分钟");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView39, new View.OnClickListener() { // from class: X.0kFi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1316430kFi.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1316430kFi viewOnClickListenerC1316430kFi, View view2) {
                String simpleName;
                viewOnClickListenerC1316430kFi.getClass();
                UsageStatisticPersistence usageStatisticPersistence = new UsageStatisticPersistence(C1316930kGW.LIZJ());
                Platform.LIZ.getClass();
                usageStatisticPersistence.LIZIZ(new C1316590kFy("", System.currentTimeMillis(), TimeUnit.MINUTES.toMillis(10L)));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(System.currentTimeMillis());
                        sb5.append(",2,");
                        sb5.append(viewOnClickListenerC1316430kFi.toString());
                        sb5.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb5.append(simpleName);
                        sb5.append(',');
                        sb5.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb5.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.deb.DebugFragment$onViewCreated$39$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_debug_DebugFragment$onViewCreated$39$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        viewGroup39.addView(commonItemView39);
        ViewGroup viewGroup40 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView40 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView40.setLeftText("加点时间：1分钟");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView40, new View.OnClickListener() { // from class: X.0kFh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1316420kFh.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1316420kFh viewOnClickListenerC1316420kFh, View view2) {
                String simpleName;
                viewOnClickListenerC1316420kFh.getClass();
                UsageStatisticPersistence usageStatisticPersistence = new UsageStatisticPersistence(C1316930kGW.LIZJ());
                Platform.LIZ.getClass();
                usageStatisticPersistence.LIZIZ(new C1316590kFy("", System.currentTimeMillis(), TimeUnit.MINUTES.toMillis(1L)));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(System.currentTimeMillis());
                        sb5.append(",2,");
                        sb5.append(viewOnClickListenerC1316420kFh.toString());
                        sb5.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb5.append(simpleName);
                        sb5.append(',');
                        sb5.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb5.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.deb.DebugFragment$onViewCreated$40$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_debug_DebugFragment$onViewCreated$40$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        viewGroup40.addView(commonItemView40);
        ViewGroup viewGroup41 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView41 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView41.setLeftText("进入后台");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView41, new ACListenerS40S0100000_2(this, 1723));
        viewGroup41.addView(commonItemView41);
        ViewGroup viewGroup42 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView42 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView42.setLeftText("进入主页");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView42, new ACListenerS40S0100000_2(this, 1724));
        viewGroup42.addView(commonItemView42);
        ViewGroup viewGroup43 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView43 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView43.setLeftText("内容偏好设置 标签");
        viewGroup43.addView(commonItemView43);
        ViewGroup viewGroup44 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView44 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        C967250bAW c967250bAWLJJI = CommonFeedServiceImpl.LJJJ().LJJI();
        if (c967250bAWLJJI != null) {
            numValueOf = Integer.valueOf(c967250bAWLJJI.LIZ());
        } else {
            numValueOf = null;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("当天可直接展示的次数 x：");
        sb5.append(numValueOf);
        commonItemView44.setRightText(StringBuilderCache.release(sb5));
        viewGroup44.addView(commonItemView44);
        ViewGroup viewGroup45 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView45 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        C967250bAW c967250bAWLJJI2 = CommonFeedServiceImpl.LJJJ().LJJI();
        if (c967250bAWLJJI2 != null) {
            numValueOf2 = Integer.valueOf(c967250bAWLJJI2.LIZIZ());
        } else {
            numValueOf2 = null;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("间隔视频数 y：");
        sb6.append(numValueOf2);
        commonItemView45.setRightText(StringBuilderCache.release(sb6));
        viewGroup45.addView(commonItemView45);
        ViewGroup viewGroup46 = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView46 = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        commonItemView46.setLeftText("清空内容偏好本地展示记录");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView46, new View.OnClickListener() { // from class: X.04tK
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1282704tK.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1282704tK viewOnClickListenerC1282704tK, View view2) {
                String simpleName;
                viewOnClickListenerC1282704tK.getClass();
                CommonFeedServiceImpl.LJJJ().LJJIJIIJI();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb7 = new StringBuilder();
                        sb7.append(System.currentTimeMillis());
                        sb7.append(",2,");
                        sb7.append(viewOnClickListenerC1282704tK.toString());
                        sb7.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb7.append(simpleName);
                        sb7.append(',');
                        sb7.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb7.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.deb.DebugFragment$onViewCreated$46$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_debug_DebugFragment$onViewCreated$46$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        viewGroup46.addView(commonItemView46);
        addConfigInformation();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0a45, viewGroup, false);
    }

    private final void addCategory(String str, String str2, View.OnClickListener onClickListener) {
        if (StringsKt__StringsKt.isBlank(str) && (str2 == null || StringsKt__StringsKt.isBlank(str2))) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id.function_container);
        CommonItemView commonItemView = new CommonItemView(_$_findCachedViewById(R.id.function_container).getContext(), null);
        if (!StringsKt__StringsKt.isBlank(str)) {
            commonItemView.setLeftText(str);
        }
        if (str2 != null && (!StringsKt__StringsKt.isBlank(str2))) {
            commonItemView.setRightText(str2);
        }
        if (onClickListener != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, onClickListener);
        }
        viewGroup.addView(commonItemView);
    }
}
