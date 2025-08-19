package com.ss.android.ugc.aweme.setting.theme;

import X.C0X4O;
import X.C0X4Y;
import X.C0XNL;
import X.C511620JvB;
import X.InterfaceC511610JvA;
import Y.ACListenerS57S0100000_20;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.lifecycle.MutableLiveData;
import androidx.transition.AutoTransition;
import androidx.transition.TransitionManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.ThemeTimeManager;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.TwilightManager;
import com.ss.android.ugc.aweme.setting.theme.views.TimeRangePicker;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Arrays;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CustomOptionBottomFragment extends AppCompatDialogFragment implements InterfaceC511610JvA, C0X4O, SceneInterface {
    public int currentSetting;
    public int currentTheme;
    public DialogInterface.OnDismissListener dismissListener;
    public boolean isThemeFollowTimeActive;
    public SkinPreviewManager switchManager;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public int darkStartHour = -1;
    public int darkStartMinute = -1;
    public int darkEndHour = -1;
    public int darkEndMinute = -1;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/setting/theme/CustomOptionBottomFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CustomOptionBottomFragment";
    }

    @Override // X.InterfaceC511610JvA
    public void onThemeChanged(int i) {
    }

    public final int getCurrentSetting() {
        return this.currentSetting;
    }

    public final int getDarkEndHour() {
        return this.darkEndHour;
    }

    public final int getDarkEndMinute() {
        return this.darkEndMinute;
    }

    public final int getDarkStartHour() {
        return this.darkStartHour;
    }

    public final int getDarkStartMinute() {
        return this.darkStartMinute;
    }

    public final DialogInterface.OnDismissListener getDismissListener() {
        return this.dismissListener;
    }

    public final SkinPreviewManager getSwitchManager() {
        return this.switchManager;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final int getCurrentSettingText() {
        if (this.currentSetting == -4) {
            return R.string.__res_0x7f117cbc;
        }
        return R.string.__res_0x7f117cbd;
    }

    public final int getCurrentTheme() {
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        SkinPreviewManager skinPreviewManager = this.switchManager;
        if (skinPreviewManager != null && (mutableLiveData = skinPreviewManager.a) != null && (value = mutableLiveData.getValue()) != null) {
            return value.intValue();
        }
        return 0;
    }

    public final boolean hasLocationPermission() {
        if (ContextCompat.checkSelfPermission(requireContext(), "android.permission.ACCESS_FINE_LOCATION") != 0 && ContextCompat.checkSelfPermission(requireContext(), "android.permission.ACCESS_COARSE_LOCATION") != 0) {
            return false;
        }
        return true;
    }

    public final void turnOnTwilight() {
        animateBS(new ALambdaS851S0100000_20(this, 691));
        this.isThemeFollowTimeActive = false;
        this.currentSetting = -3;
        updateThemeByTwilight();
    }

    public final boolean updateThemeByTwilight() {
        boolean z = true;
        int i = !TwilightManager.getInstance().isNight() ? 1 : 0;
        if (getCurrentTheme() == i) {
            z = false;
        }
        setCurrentTheme(i);
        return z;
    }

    public CustomOptionBottomFragment() {
        this.currentSetting = -3;
        if (TiktokSkinHelper.currentSetting() < 0) {
            int iCurrentSetting = TiktokSkinHelper.currentSetting();
            this.currentSetting = iCurrentSetting;
            if (iCurrentSetting == -4) {
                this.isThemeFollowTimeActive = true;
            }
        }
        updateTimeRange();
    }

    private final void updateTimeRange() {
        int[] timeRange = ThemeTimeManager.INSTANCE.getTimeRange();
        if (this.darkStartHour == -1 || this.darkStartMinute == -1 || this.darkEndHour == -1 || this.darkEndMinute == -1) {
            this.darkEndHour = timeRange[0];
            this.darkEndMinute = timeRange[1];
            this.darkStartHour = timeRange[2];
            this.darkStartMinute = timeRange[3];
        }
    }

    public final void onTimeChanged() {
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(11);
        int i2 = calendar.get(12);
        int i3 = this.darkStartHour;
        int i4 = this.darkStartMinute;
        int i5 = this.darkEndHour;
        int i6 = this.darkEndMinute;
        boolean zIsInTimeRange = ThemeTimeManager.INSTANCE.isInTimeRange(i, i2, i3, i4, i5, i6);
        int i7 = 1;
        if (i3 != i5 || i4 != i6 ? zIsInTimeRange : !(i != i3 || i2 != i4)) {
            i7 = 0;
        }
        setCurrentTheme(i7);
    }

    private final void initPickerPosition() {
        int i = this.currentSetting;
        if (i == -4) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.npj);
            ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.npj).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.topToTop = R.id._125_res_0x7f0ab654;
            layoutParams2.bottomToBottom = R.id._125_res_0x7f0ab654;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById, layoutParams2);
            return;
        }
        if (i != -3) {
            return;
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.npj);
        ViewGroup.LayoutParams layoutParams3 = _$_findCachedViewById(R.id.npj).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
        layoutParams4.topToTop = R.id._1___res_0x7f0ab816;
        layoutParams4.bottomToBottom = R.id._1___res_0x7f0ab816;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById2, layoutParams4);
    }

    public final void setCurrentSetting(int i) {
        this.currentSetting = i;
    }

    public final void setDarkEndHour(int i) {
        this.darkEndHour = i;
    }

    public final void setDarkEndMinute(int i) {
        this.darkEndMinute = i;
    }

    public final void setDarkStartHour(int i) {
        this.darkStartHour = i;
    }

    public final void setDarkStartMinute(int i) {
        this.darkStartMinute = i;
    }

    public final void setDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.dismissListener = onDismissListener;
    }

    public final void setSwitchManager(SkinPreviewManager skinPreviewManager) {
        this.switchManager = skinPreviewManager;
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return new BottomSheetDialog(requireContext(), R.style.__res_0x7f120ab5);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        DialogInterface.OnDismissListener onDismissListener = this.dismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialog);
        }
    }

    private final void setCurrentTheme(int i) {
        SkinPreviewManager skinPreviewManager;
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        Integer value;
        SkinPreviewManager skinPreviewManager2 = this.switchManager;
        if ((skinPreviewManager2 == null || (mutableLiveData2 = skinPreviewManager2.a) == null || (value = mutableLiveData2.getValue()) == null || i != value.intValue()) && (skinPreviewManager = this.switchManager) != null && (mutableLiveData = skinPreviewManager.a) != null) {
            mutableLiveData.setValue(Integer.valueOf(i));
        }
        this.currentTheme = i;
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

    public final void animateBS(Function0<Unit> changeHeight) {
        Intrinsics.checkNotNullParameter(changeHeight, "changeHeight");
        AutoTransition autoTransition = new AutoTransition();
        autoTransition.LJFF(new FastOutSlowInInterpolator());
        autoTransition.setDuration(300L);
        ViewParent parent = _$_findCachedViewById(R.id.a_x_res_0x7f0a0c61).getParent().getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        TransitionManager.beginDelayedTransition((ViewGroup) parent, autoTransition);
        changeHeight.invoke();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._125_res_0x7f0ab654), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.setting.theme.CustomOptionBottomFragment.onViewCreated.1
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
                String string;
                String string2;
                String str;
                CustomOptionBottomFragment customOptionBottomFragment = CustomOptionBottomFragment.this;
                customOptionBottomFragment.animateBS(new ALambdaS851S0100000_20(customOptionBottomFragment, 688));
                CustomOptionBottomFragment customOptionBottomFragment2 = CustomOptionBottomFragment.this;
                customOptionBottomFragment2.isThemeFollowTimeActive = true;
                customOptionBottomFragment2.updateThemeByTime((TimeRangePicker) customOptionBottomFragment2._$_findCachedViewById(R.id.foo), ((TimeRangePicker) CustomOptionBottomFragment.this._$_findCachedViewById(R.id.foo)).getStartHour(), ((TimeRangePicker) CustomOptionBottomFragment.this._$_findCachedViewById(R.id.foo)).getStartMinute(), ((TimeRangePicker) CustomOptionBottomFragment.this._$_findCachedViewById(R.id.foo)).getEndHour(), ((TimeRangePicker) CustomOptionBottomFragment.this._$_findCachedViewById(R.id.foo)).getEndMinute());
                CustomOptionBottomFragment.this.setCurrentSetting(-4);
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                Bundle arguments = CustomOptionBottomFragment.this.getArguments();
                String simpleName = null;
                if (arguments != null) {
                    string = arguments.getString("previous_page");
                } else {
                    string = null;
                }
                eventMapBuilder.appendParam("previous_page", string);
                Bundle arguments2 = CustomOptionBottomFragment.this.getArguments();
                if (arguments2 != null) {
                    string2 = arguments2.getString("enter_method");
                } else {
                    string2 = null;
                }
                eventMapBuilder.appendParam("enter_method", string2);
                if (CustomOptionBottomFragment.this.getCurrentTheme() == 0) {
                    str = "dark";
                } else {
                    str = "light";
                }
                eventMapBuilder.appendParam("current_theme", str);
                eventMapBuilder.appendParam("to_options", "custom");
                String str2 = String.format("%02d%02d", Arrays.copyOf(new Object[]{Integer.valueOf(((TimeRangePicker) CustomOptionBottomFragment.this._$_findCachedViewById(R.id.foo)).getStartHour()), Integer.valueOf(((TimeRangePicker) CustomOptionBottomFragment.this._$_findCachedViewById(R.id.foo)).getStartMinute())}, 2));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                eventMapBuilder.appendParam("dark_start_time", str2);
                String str3 = String.format("%02d%02d", Arrays.copyOf(new Object[]{Integer.valueOf(((TimeRangePicker) CustomOptionBottomFragment.this._$_findCachedViewById(R.id.foo)).getEndHour()), Integer.valueOf(((TimeRangePicker) CustomOptionBottomFragment.this._$_findCachedViewById(R.id.foo)).getEndMinute())}, 2));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                eventMapBuilder.appendParam("dark_end_time", str3);
                String str4 = String.format("%02d%02d", Arrays.copyOf(new Object[]{Integer.valueOf(((TimeRangePicker) CustomOptionBottomFragment.this._$_findCachedViewById(R.id.foo)).getEndHour()), Integer.valueOf(((TimeRangePicker) CustomOptionBottomFragment.this._$_findCachedViewById(R.id.foo)).getEndMinute())}, 2));
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                eventMapBuilder.appendParam("light_start_time", str4);
                String str5 = String.format("%02d%02d", Arrays.copyOf(new Object[]{Integer.valueOf(((TimeRangePicker) CustomOptionBottomFragment.this._$_findCachedViewById(R.id.foo)).getStartHour()), Integer.valueOf(((TimeRangePicker) CustomOptionBottomFragment.this._$_findCachedViewById(R.id.foo)).getStartMinute())}, 2));
                Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                eventMapBuilder.appendParam("light_end_time", str5);
                C0X4Y.LIZIZ("change_theme_advanced_options", eventMapBuilder.builder());
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.the.CustomOptionBottomFragment$onViewCreated$1", "com_ss_android_ugc_aweme_setting_theme_CustomOptionBottomFragment$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._1___res_0x7f0ab816), new ACListenerS57S0100000_20(this, 158));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._13e_res_0x7f0ab661), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.setting.theme.CustomOptionBottomFragment.onViewCreated.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, AnonymousClass3.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(AnonymousClass3 anonymousClass3, View view2) {
                String simpleName;
                CustomOptionBottomFragment customOptionBottomFragment = CustomOptionBottomFragment.this;
                customOptionBottomFragment.animateBS(new ALambdaS851S0100000_20(customOptionBottomFragment, 689));
                if (((TimeRangePicker) CustomOptionBottomFragment.this._$_findCachedViewById(R.id.orn)).c != -1) {
                    ((TimeRangePicker) CustomOptionBottomFragment.this._$_findCachedViewById(R.id.foo)).LIZLLL(((TimeRangePicker) CustomOptionBottomFragment.this._$_findCachedViewById(R.id.orn)).getEndHour(), ((TimeRangePicker) CustomOptionBottomFragment.this._$_findCachedViewById(R.id.orn)).getEndMinute(), ((TimeRangePicker) CustomOptionBottomFragment.this._$_findCachedViewById(R.id.orn)).getStartHour(), ((TimeRangePicker) CustomOptionBottomFragment.this._$_findCachedViewById(R.id.orn)).getStartMinute());
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass3.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.the.CustomOptionBottomFragment$onViewCreated$3", "com_ss_android_ugc_aweme_setting_theme_CustomOptionBottomFragment$onViewCreated$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._2kq_res_0x7f0ab9bc), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.setting.theme.CustomOptionBottomFragment.onViewCreated.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, AnonymousClass4.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(AnonymousClass4 anonymousClass4, View view2) {
                String simpleName;
                CustomOptionBottomFragment customOptionBottomFragment = CustomOptionBottomFragment.this;
                customOptionBottomFragment.animateBS(new ALambdaS851S0100000_20(customOptionBottomFragment, 690));
                if (((TimeRangePicker) CustomOptionBottomFragment.this._$_findCachedViewById(R.id.foo)).c != -1) {
                    ((TimeRangePicker) CustomOptionBottomFragment.this._$_findCachedViewById(R.id.orn)).LIZLLL(((TimeRangePicker) CustomOptionBottomFragment.this._$_findCachedViewById(R.id.foo)).getEndHour(), ((TimeRangePicker) CustomOptionBottomFragment.this._$_findCachedViewById(R.id.foo)).getEndMinute(), ((TimeRangePicker) CustomOptionBottomFragment.this._$_findCachedViewById(R.id.foo)).getStartHour(), ((TimeRangePicker) CustomOptionBottomFragment.this._$_findCachedViewById(R.id.foo)).getStartMinute());
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass4.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.the.CustomOptionBottomFragment$onViewCreated$4", "com_ss_android_ugc_aweme_setting_theme_CustomOptionBottomFragment$onViewCreated$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        ((TimeRangePicker) _$_findCachedViewById(R.id.foo)).setOnTimeRangeChangeListener(this);
        ((TimeRangePicker) _$_findCachedViewById(R.id.orn)).setOnTimeRangeChangeListener(this);
        ((TimeRangePicker) _$_findCachedViewById(R.id.foo)).setStartTimeFormat("%02d:%02d");
        ((TimeRangePicker) _$_findCachedViewById(R.id.foo)).setEndTimeFormat("%02d:%02d");
        ((TimeRangePicker) _$_findCachedViewById(R.id.orn)).setStartTimeFormat("%02d:%02d");
        ((TimeRangePicker) _$_findCachedViewById(R.id.orn)).setEndTimeFormat("%02d:%02d");
        updateTimeRange();
        ((TimeRangePicker) _$_findCachedViewById(R.id.foo)).LIZLLL(this.darkStartHour, this.darkStartMinute, this.darkEndHour, this.darkEndMinute);
        ((TimeRangePicker) _$_findCachedViewById(R.id.orn)).LIZLLL(this.darkEndHour, this.darkEndMinute, this.darkStartHour, this.darkStartMinute);
        initPickerPosition();
        C511620JvB.LIZ(1, view);
        if (this.currentSetting == -4) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.pf_);
            ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.pf_).getLayoutParams();
            layoutParams.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById, layoutParams);
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.npj);
            ViewGroup.LayoutParams layoutParams2 = _$_findCachedViewById(R.id.npj).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams2;
            layoutParams3.topToTop = R.id._125_res_0x7f0ab654;
            layoutParams3.bottomToBottom = R.id._125_res_0x7f0ab654;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById2, layoutParams3);
        }
    }

    @Override // X.C0X4O
    public void onScrollStateChanged(TimeRangePicker picker, int i) {
        String string;
        String str;
        Intrinsics.checkNotNullParameter(picker, "picker");
        if (i == 0) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            Bundle arguments = getArguments();
            String string2 = null;
            if (arguments != null) {
                string = arguments.getString("previous_page");
            } else {
                string = null;
            }
            eventMapBuilder.appendParam("previous_page", string);
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                string2 = arguments2.getString("enter_method");
            }
            eventMapBuilder.appendParam("enter_method", string2);
            if (getCurrentTheme() == 0) {
                str = "dark";
            } else {
                str = "light";
            }
            eventMapBuilder.appendParam("current_theme", str);
            eventMapBuilder.appendParam("to_options", "custom");
            String str2 = String.format("%02d%02d", Arrays.copyOf(new Object[]{Integer.valueOf(((TimeRangePicker) _$_findCachedViewById(R.id.foo)).getStartHour()), Integer.valueOf(((TimeRangePicker) _$_findCachedViewById(R.id.foo)).getStartMinute())}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            eventMapBuilder.appendParam("dark_start_time", str2);
            String str3 = String.format("%02d%02d", Arrays.copyOf(new Object[]{Integer.valueOf(((TimeRangePicker) _$_findCachedViewById(R.id.foo)).getEndHour()), Integer.valueOf(((TimeRangePicker) _$_findCachedViewById(R.id.foo)).getEndMinute())}, 2));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            eventMapBuilder.appendParam("dark_end_time", str3);
            String str4 = String.format("%02d%02d", Arrays.copyOf(new Object[]{Integer.valueOf(((TimeRangePicker) _$_findCachedViewById(R.id.foo)).getEndHour()), Integer.valueOf(((TimeRangePicker) _$_findCachedViewById(R.id.foo)).getEndMinute())}, 2));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            eventMapBuilder.appendParam("light_start_time", str4);
            String str5 = String.format("%02d%02d", Arrays.copyOf(new Object[]{Integer.valueOf(((TimeRangePicker) _$_findCachedViewById(R.id.foo)).getStartHour()), Integer.valueOf(((TimeRangePicker) _$_findCachedViewById(R.id.foo)).getStartMinute())}, 2));
            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
            eventMapBuilder.appendParam("light_end_time", str5);
            C0X4Y.LIZIZ("change_theme_advanced_options", eventMapBuilder.builder());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3294, viewGroup, false);
    }

    public final boolean updateThemeByTime(TimeRangePicker timeRangePicker, int i, int i2, int i3, int i4) {
        int i5;
        Calendar calendar = Calendar.getInstance();
        int i6 = calendar.get(11);
        int i7 = calendar.get(12);
        boolean zIsInTimeRange = ThemeTimeManager.INSTANCE.isInTimeRange(i6, i7, i, i2, i3, i4);
        boolean z = true;
        if (i != i3 || i2 != i4 ? !(timeRangePicker == null || Intrinsics.areEqual(timeRangePicker, _$_findCachedViewById(R.id.foo)) ? !zIsInTimeRange : Intrinsics.areEqual(timeRangePicker, _$_findCachedViewById(R.id.orn)) && zIsInTimeRange) : !(i6 != i || i7 != i2)) {
            i5 = 0;
        } else {
            i5 = 1;
        }
        if (i5 == getCurrentTheme()) {
            z = false;
        }
        setCurrentTheme(i5);
        return z;
    }

    @Override // X.C0X4O
    public void onTimeRangeChanged(TimeRangePicker picker, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(picker, "picker");
        String str = "次日";
        String str2 = "";
        if (i <= i3 && (i != i3 || i2 <= i4)) {
            if (i3 > i || (i == i3 && i4 > i2)) {
                str2 = "次日";
                str = "";
            } else {
                str = "";
            }
        }
        if (Intrinsics.areEqual(picker, _$_findCachedViewById(R.id.foo))) {
            TextView textView = (TextView) _$_findCachedViewById(R.id._13f_res_0x7f0ab662);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("%02d:%02d-");
            sb.append(str);
            sb.append("%02d:%02d");
            String str3 = String.format(StringBuilderCache.release(sb), Arrays.copyOf(new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)}, 4));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            textView.setText(str3);
            TextView textView2 = (TextView) _$_findCachedViewById(R.id._2kr_res_0x7f0ab9bd);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("%02d:%02d-");
            sb2.append(str2);
            sb2.append("%02d:%02d");
            String str4 = String.format(StringBuilderCache.release(sb2), Arrays.copyOf(new Object[]{Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i), Integer.valueOf(i2)}, 4));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            textView2.setText(str4);
            this.darkStartHour = i;
            this.darkStartMinute = i2;
            this.darkEndHour = i3;
            this.darkEndMinute = i4;
        } else if (Intrinsics.areEqual(picker, _$_findCachedViewById(R.id.orn))) {
            TextView textView3 = (TextView) _$_findCachedViewById(R.id._13f_res_0x7f0ab662);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("%02d:%02d-");
            sb3.append(str2);
            sb3.append("%02d:%02d");
            String str5 = String.format(StringBuilderCache.release(sb3), Arrays.copyOf(new Object[]{Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i), Integer.valueOf(i2)}, 4));
            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
            textView3.setText(str5);
            TextView textView4 = (TextView) _$_findCachedViewById(R.id._2kr_res_0x7f0ab9bd);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("%02d:%02d-");
            sb4.append(str);
            sb4.append("%02d:%02d");
            String str6 = String.format(StringBuilderCache.release(sb4), Arrays.copyOf(new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)}, 4));
            Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
            textView4.setText(str6);
            this.darkStartHour = i3;
            this.darkStartMinute = i4;
            this.darkEndHour = i;
            this.darkEndMinute = i2;
        }
        if (this.currentSetting != -4) {
            return;
        }
        updateThemeByTime(picker, i, i2, i3, i4);
    }
}
