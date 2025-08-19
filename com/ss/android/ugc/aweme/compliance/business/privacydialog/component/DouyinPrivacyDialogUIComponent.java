package com.ss.android.ugc.aweme.compliance.business.privacydialog.component;

import X.C1865690yXc;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS43S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.privacydialog.ui.IPrivacyDialogUIComponent;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.dialog.PrivacyPolicyDialogNew;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.service.PrivacyDialogManagerService;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.util.PrivacyDialogManageUtil;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes52.dex */
public final class DouyinPrivacyDialogUIComponent implements IPrivacyDialogUIComponent {
    public static volatile DouyinPrivacyDialogUIComponent LJIILJJIL;
    public TextView LIZ;
    public TextView LIZIZ;
    public TextView LIZJ;
    public TextView LIZLLL;
    public TextView LJ;
    public TextView LJFF;
    public TextView LJI;
    public TextView LJII;
    public TextView LJIIIIZZ;
    public LinearLayout LJIIIZ;
    public LinearLayout LJIIJ;
    public LinearLayout LJIIJJI;
    public LinearLayout LJIIL;
    public LinearLayout LJIILIIL;

    public static DouyinPrivacyDialogUIComponent LIZJ() {
        if (LJIILJJIL == null) {
            synchronized (DouyinPrivacyDialogUIComponent.class) {
                if (LJIILJJIL == null) {
                    LJIILJJIL = new DouyinPrivacyDialogUIComponent();
                }
            }
        }
        return LJIILJJIL;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.privacydialog.ui.IPrivacyDialogUIComponent
    public final DouyinPrivacyDialogUIComponent LIZ() {
        return this;
    }

    public static IPrivacyDialogUIComponent LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPrivacyDialogUIComponent.class, false);
        if (serviceFromMap != null) {
            return (IPrivacyDialogUIComponent) serviceFromMap;
        }
        return LIZJ();
    }

    public final void LJFF(PrivacyPolicyDialogNew dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Window window = dialog.getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2);
        }
    }

    public final void LJ(PrivacyPolicyDialogNew dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Window window = dialog.getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 2);
            window.setDimAmount(0.5f);
        }
    }

    public final void LIZLLL(PrivacyPolicyDialogNew dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.setCancelable(false);
        dialog.setCanceledOnTouchOutside(false);
        this.LIZ = (TextView) dialog.findViewById(R.id.title);
        this.LIZIZ = (TextView) dialog.findViewById(R.id.content);
        this.LJIILIIL = (LinearLayout) dialog.findViewById(R.id.wh9);
        this.LJIIIZ = (LinearLayout) dialog.findViewById(R.id.content_layout);
        this.LIZJ = (TextView) dialog.findViewById(R.id.ew1);
        this.LIZLLL = (TextView) dialog.findViewById(R.id._1uh_res_0x7f0ab4fc);
        this.LJ = (TextView) dialog.findViewById(R.id._1ui_res_0x7f0ab4fd);
        this.LJFF = (TextView) dialog.findViewById(R.id._10n_res_0x7f0ab5f2);
        this.LJI = (TextView) dialog.findViewById(R.id._10o_res_0x7f0ab5f3);
        this.LJII = (TextView) dialog.findViewById(R.id._1_f_res_0x7f0ab77a);
        this.LJIIIIZZ = (TextView) dialog.findViewById(R.id._3ih_res_0x7f0abfae);
        this.LJIIJ = (LinearLayout) dialog.findViewById(R.id.uol);
        this.LJIIJJI = (LinearLayout) dialog.findViewById(R.id.f01);
        this.LJIIL = (LinearLayout) dialog.findViewById(R.id.f02);
        TextView textView = this.LIZJ;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS43S0100000_6(dialog, 3));
        }
        TextView textView2 = this.LIZLLL;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS19S0200000_6(dialog, this, 0));
        }
        TextView textView3 = this.LJFF;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS43S0100000_6(dialog, 4));
        }
        TextView textView4 = this.LJ;
        if (textView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS43S0100000_6(dialog, 5));
        }
        TextView textView5 = this.LJI;
        if (textView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new ACListenerS43S0100000_6(dialog, 6));
        }
        TextView textView6 = this.LJII;
        if (textView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, new ACListenerS43S0100000_6(dialog, 7));
        }
        TextView textView7 = this.LJIIIIZZ;
        if (textView7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView7, new ACListenerS43S0100000_6(dialog, 8));
        }
        LJII(dialog);
    }

    public final void LJII(final Dialog dialog) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        LinearLayout linearLayout = this.LJIIJ;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        LinearLayout linearLayout2 = this.LJIIJJI;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        LinearLayout linearLayout3 = this.LJIIL;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(8);
        }
        TextView textView = this.LIZ;
        String string6 = null;
        if (textView != null) {
            Context context = dialog.getContext();
            if (context != null) {
                string5 = context.getString(R.string.__res_0x7f111e4a);
            } else {
                string5 = null;
            }
            textView.setText(string5);
        }
        TextView textView2 = this.LIZIZ;
        if (textView2 != null) {
            Context context2 = dialog.getContext();
            if (context2 != null) {
                string4 = context2.getString(R.string.__res_0x7f111e43);
            } else {
                string4 = null;
            }
            textView2.setText(string4);
        }
        Context context3 = dialog.getContext();
        if (context3 != null) {
            string = context3.getString(R.string.__res_0x7f111e43);
        } else {
            string = null;
        }
        SpannableString spannableString = new SpannableString(string);
        Context context4 = dialog.getContext();
        if (context4 != null) {
            string2 = context4.getString(R.string.__res_0x7f11b605);
        } else {
            string2 = null;
        }
        Context context5 = dialog.getContext();
        if (context5 != null) {
            string3 = context5.getString(R.string.__res_0x7f11b5d5);
        } else {
            string3 = null;
        }
        Context context6 = dialog.getContext();
        if (context6 != null) {
            string6 = context6.getString(R.string.__res_0x7f11b5f8);
        }
        Intrinsics.checkNotNull(string);
        Intrinsics.checkNotNull(string2);
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string, string2, 0, false, 6, (Object) null);
        int length = iIndexOf$default + string2.length();
        Intrinsics.checkNotNull(string3);
        int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) string, string3, 0, false, 6, (Object) null);
        int length2 = iIndexOf$default2 + string3.length();
        Intrinsics.checkNotNull(string6);
        int iIndexOf$default3 = StringsKt__StringsKt.indexOf$default((CharSequence) string, string6, 0, false, 6, (Object) null);
        int length3 = string6.length() + iIndexOf$default3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dialog.getContext().getResources(), R.color.__res_0x7f0601f4)), iIndexOf$default, length, 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dialog.getContext().getResources(), R.color.__res_0x7f0601f4)), iIndexOf$default2, length2, 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dialog.getContext().getResources(), R.color.__res_0x7f0601f4)), iIndexOf$default3, length3, 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0Bl6
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                Intent intent = new Intent();
                intent.putExtra("show_load_dialog", true);
                intent.setData(Uri.parse(ComplianceBusinessServiceImpl.LIZ().getUserAgreementProtocol()));
                Dialog dialog2 = dialog;
                Intrinsics.checkNotNull(dialog2);
                AppBaseUtils.LIZJ(dialog2.getContext(), intent);
                PrivacyDialogManagerService.LJFF().LIZ(dialog, "click_app_protocol");
            }
        }, iIndexOf$default, length, 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0Bl7
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                Intent intent = new Intent();
                intent.putExtra("show_load_dialog", true);
                intent.setData(Uri.parse(ComplianceBusinessServiceImpl.LIZ().getBasicServiceProtocol()));
                Dialog dialog2 = dialog;
                Intrinsics.checkNotNull(dialog2);
                AppBaseUtils.LIZJ(dialog2.getContext(), intent);
                PrivacyDialogManagerService.LJFF().LIZ(dialog, "click_basic_service");
            }
        }, iIndexOf$default2, length2, 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0Bl8
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                Intent intent = new Intent();
                intent.putExtra("show_load_dialog", true);
                intent.setData(Uri.parse(ComplianceBusinessServiceImpl.LIZ().getPrivacyPolicyProtocol()));
                Dialog dialog2 = dialog;
                Intrinsics.checkNotNull(dialog2);
                AppBaseUtils.LIZJ(dialog2.getContext(), intent);
                PrivacyDialogManagerService.LJFF().LIZ(dialog, "click_privacy_policy");
            }
        }, iIndexOf$default3, length3, 33);
        TextView textView3 = this.LIZIZ;
        if (textView3 != null) {
            textView3.setMovementMethod(LinkMovementMethod.getInstance());
        }
        TextView textView4 = this.LIZIZ;
        if (textView4 != null) {
            textView4.setText(spannableString);
        }
    }

    public final void LJI(PrivacyPolicyDialogNew dialog, boolean z) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (z) {
            SharedPreferences sharedPreferences = PrivacyDialogManageUtil.LIZ;
            LinearLayout linearLayout = this.LJIIIZ;
            LinearLayout linearLayout2 = this.LJIILIIL;
            ViewGroup.LayoutParams layoutParams3 = null;
            try {
                int screenHeight = UIUtils.getScreenHeight(dialog.getContext());
                if (screenHeight > 0) {
                    AhaUtil.Companion.getClass();
                    if (screenHeight < C1865690yXc.LIZ(550.0f)) {
                        if (linearLayout == null) {
                            layoutParams2 = null;
                        } else {
                            layoutParams2 = linearLayout.getLayoutParams();
                        }
                        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams2;
                        layoutParams4.height = C1865690yXc.LIZ(200.0f);
                        if (linearLayout != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams4);
                        }
                        if (linearLayout2 != null) {
                            layoutParams3 = linearLayout2.getLayoutParams();
                        }
                        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) layoutParams3;
                        int iLIZ = C1865690yXc.LIZ(6.0f);
                        layoutParams5.setMargins(iLIZ, iLIZ, iLIZ, iLIZ);
                        if (linearLayout2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams5);
                            return;
                        }
                        return;
                    }
                    if (linearLayout == null) {
                        layoutParams = null;
                    } else {
                        layoutParams = linearLayout.getLayoutParams();
                    }
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) layoutParams;
                    layoutParams6.height = C1865690yXc.LIZ(326.0f);
                    if (linearLayout != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams6);
                    }
                    if (linearLayout2 != null) {
                        layoutParams3 = linearLayout2.getLayoutParams();
                    }
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) layoutParams3;
                    int iLIZ2 = C1865690yXc.LIZ(56.0f);
                    layoutParams7.setMargins(iLIZ2, iLIZ2, iLIZ2, iLIZ2);
                    if (linearLayout2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams7);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.privacydialog.uti.PrivacyDialogManageUtil", "res6diheifnee", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
