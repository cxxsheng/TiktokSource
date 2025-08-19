package com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.fragment;

import X.AbstractC1315490kEC;
import X.C446140HUr;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenDialogController;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.widget.TeenDescItem;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes23.dex */
public class TeenOpenFragment extends AbstractC1315490kEC {
    public Map<Integer, View> h = new LinkedHashMap();

    @Override // X.AbstractC1315490kEC
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d0a65;
    }

    @Override // X.AbstractC1315490kEC, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/teenmode/ui/fragment/TeenOpenFragment";
    }

    @Override // X.AbstractC1315490kEC, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenOpenFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.h.clear();
    }

    @Override // X.AbstractC1315490kEC
    public final void onClickOpen() {
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        if (!ComplianceManager.LJIIIZ()) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            SmartRouter.buildRoute(contextRequireContext, "//external/teen_new_user_guide").open();
        } else {
            Lazy lazy = TeenageEERefactorExp.LIZ;
            TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(217), AFLambdaS326S0000000_28.get$arr$(218));
            super.onClickOpen();
        }
    }

    public final Pair<SpannableString, Boolean> xV() {
        boolean z;
        String string = getString(R.string.__res_0x7f1100f2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R.string.__res_0x7f1100f5);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        SpannableString spannableString = new SpannableString(string);
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string, string2, 0, false, 6, (Object) null);
        final Context context = getContext();
        if (iIndexOf$default > 0 && context != null) {
            int length = string2.length() + iIndexOf$default;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.053A
                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    C1315250kDo.LJIILLIIL(context);
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    ds.setUnderlineText(false);
                }
            }, iIndexOf$default, length, 33);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601f2)), iIndexOf$default, length, 33);
            z = true;
        } else {
            z = false;
        }
        return new Pair<>(spannableString, Boolean.valueOf(z));
    }

    public final View _$_findCachedViewById(int i) {
        if (this.h == null) {
            this.h = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.h.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.h.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC1315490kEC, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        boolean z;
        TextView textView;
        View view2;
        TeenDescItem teenDescItem;
        TextView textView2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            z = arguments.getBoolean("TEEN_NEW_INTRO_AB_KEY", false);
        } else {
            z = false;
        }
        if (z) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.z7_);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(8);
            }
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.z7__res_0x7f0aaa7a);
            if (view_$_findCachedViewById2 != null) {
                view_$_findCachedViewById2.setVisibility(0);
            }
            Pair<SpannableString, Boolean> pairXV = xV();
            SpannableString first = pairXV.getFirst();
            boolean zBooleanValue = pairXV.getSecond().booleanValue();
            TextView textView3 = (TextView) _$_findCachedViewById(R.id.z8_);
            if (textView3 != null) {
                textView3.setText(first);
            }
            if (zBooleanValue && (textView2 = (TextView) _$_findCachedViewById(R.id.z8_)) != null) {
                textView2.setMovementMethod(new LinkMovementMethod());
            }
            View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.h3a);
            if (view_$_findCachedViewById3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById3, new View.OnClickListener() { // from class: X.0503
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        ViewEventTracker.onViewClick(view3);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view3);
                        } else {
                            OperateMonitor.onClick(view3, AnonymousClass0503.class.getName());
                            LIZ(this, view3);
                        }
                    }

                    public static void LIZ(AnonymousClass0503 anonymousClass0503, View view3) {
                        String simpleName;
                        anonymousClass0503.getClass();
                        if (!NoDoubleClickUtils.isDoubleClick(view3)) {
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            TeenDialogController.LIZ.getClass();
                            String str = TeenDialogController.LJIIIIZZ;
                            if (str == null) {
                                str = "";
                            }
                            eventMapBuilderNewBuilder.appendParam("UI_ID", str);
                            Object obj = TeenDialogController.LIZJ;
                            if (obj == null) {
                                obj = "0";
                            }
                            eventMapBuilderNewBuilder.appendParam("user_type", obj);
                            eventMapBuilderNewBuilder.appendParam("enter_from", "teen_mode_alert");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_experience_more_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenintropage.utils.TeenIntroMobUtils", "com.ss.android.ugc.aweme.compliance.protection.teenintropage.utils.TeenIntroMobUtils", "mobClickExperienceMore", "()V", "0");
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(anonymousClass0503.toString());
                                sb.append(',');
                                if (view3 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view3.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.ui.fra.TeenOpenFragment$initNewIntroBottomArea$1$1", "com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_fragment_TeenOpenFragment$initNewIntroBottomArea$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.sld);
            if (view_$_findCachedViewById4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById4, new ACListenerS40S0100000_2(this, 5));
            }
        } else {
            View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.z7_);
            if (view_$_findCachedViewById5 != null) {
                view_$_findCachedViewById5.setVisibility(0);
            }
            View view_$_findCachedViewById6 = _$_findCachedViewById(R.id.z7__res_0x7f0aaa7a);
            if (view_$_findCachedViewById6 != null) {
                view_$_findCachedViewById6.setVisibility(8);
            }
            Pair<SpannableString, Boolean> pairXV2 = xV();
            SpannableString first2 = pairXV2.getFirst();
            boolean zBooleanValue2 = pairXV2.getSecond().booleanValue();
            TextView textView4 = (TextView) _$_findCachedViewById(R.id.z4j);
            if (textView4 != null) {
                textView4.setText(first2);
            }
            if (zBooleanValue2 && (textView = (TextView) _$_findCachedViewById(R.id.z4j)) != null) {
                textView.setMovementMethod(new LinkMovementMethod());
            }
        }
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        if (ComplianceManager.LJFF() && (view2 = getView()) != null && (teenDescItem = (TeenDescItem) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.z60)) != null) {
            Context context = teenDescItem.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String strLIZ = C446140HUr.LIZ(context);
            String stringAppName = AppContextManager.INSTANCE.getStringAppName();
            String string = teenDescItem.getContext().getString(R.string.__res_0x7f11894d);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String strReplace$default = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(string, "%1$s", strLIZ, false, 4, (Object) null), "%2$s", stringAppName, false, 4, (Object) null);
            SpannableString spannableString = new SpannableString(strReplace$default);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 2, StringsKt__StringsKt.indexOf$default((CharSequence) strReplace$default, stringAppName, 0, false, 6, (Object) null) + stringAppName.length() + 1, 33);
            teenDescItem.setSubTitle(spannableString);
        }
        Lazy lazy = TeenageEERefactorExp.LIZ;
        TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(215), AFLambdaS326S0000000_28.get$arr$(216));
    }
}
