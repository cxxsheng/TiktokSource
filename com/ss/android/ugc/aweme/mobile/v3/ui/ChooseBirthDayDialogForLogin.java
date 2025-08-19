package com.ss.android.ugc.aweme.mobile.v3.ui;

import X.C10QB;
import X.C819460VyX;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS53S0100000_16;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.datepicker.DatePicker;
import com.ss.android.ugc.aweme.profile.ui.ChooseBirthdayDialog;
import java.util.Calendar;
import java.util.Date;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ChooseBirthDayDialogForLogin extends ChooseBirthdayDialog {
    public static final C819460VyX Companion = new Object() { // from class: X.0VyX
    };
    public DmtTextView cancelBtnV2;
    public DmtTextView confirmBtnV2;
    public Date dialogDefaultDate;
    public Calendar dialogEndDate;
    public Calendar dialogStartDate;
    public Integer dialogStartYear;
    public Function0<Unit> dismissCallback;
    public FrameLayout titleBarV2;

    public final Date getDialogDefaultDate() {
        return this.dialogDefaultDate;
    }

    public final Calendar getDialogEndDate() {
        return this.dialogEndDate;
    }

    public final Calendar getDialogStartDate() {
        return this.dialogStartDate;
    }

    public final Integer getDialogStartYear() {
        return this.dialogStartYear;
    }

    public final Function0<Unit> getDismissCallback() {
        return this.dismissCallback;
    }

    @JvmStatic
    public static final ChooseBirthDayDialogForLogin newInstance() {
        Companion.getClass();
        return new ChooseBirthDayDialogForLogin();
    }

    public final void setDialogDefaultDate(Date date) {
        this.dialogDefaultDate = date;
    }

    public final void setDialogEndDate(Calendar calendar) {
        this.dialogEndDate = calendar;
    }

    public final void setDialogStartDate(Calendar calendar) {
        this.dialogStartDate = calendar;
    }

    public final void setDialogStartYear(Integer num) {
        this.dialogStartYear = num;
    }

    public final void setDismissCallback(Function0<Unit> function0) {
        this.dismissCallback = function0;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        Function0<Unit> function0 = this.dismissCallback;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void setEndDate(Calendar upperBoundDate) {
        Intrinsics.checkNotNullParameter(upperBoundDate, "upperBoundDate");
        DatePicker datePicker = get_picker();
        if (datePicker != null) {
            datePicker.setUpperBoundDate(upperBoundDate);
        }
    }

    public final void setStartDate(Calendar lowerBoundDate) {
        Intrinsics.checkNotNullParameter(lowerBoundDate, "lowerBoundDate");
        DatePicker datePicker = get_picker();
        if (datePicker != null) {
            datePicker.setLowerBoundDate(lowerBoundDate);
        }
    }

    public final void setStartYear(int i) {
        DatePicker datePicker = get_picker();
        if (datePicker != null) {
            datePicker.setStartYear(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setDefaultDate(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r0 = "date"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.util.GregorianCalendar r6 = new java.util.GregorianCalendar
            java.lang.String r0 = "GMT"
            java.util.TimeZone r0 = java.util.TimeZone.getTimeZone(r0)
            r6.<init>(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            r4 = -1
            if (r0 != 0) goto L35
            long r2 = X.C207520162h.LJIIIIZZ(r8)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L35
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r2 = r2 * r0
            r6.setTimeInMillis(r2)
        L27:
            com.ss.android.ugc.aweme.common.widget.datepicker.DatePicker r1 = r7.get_picker()
            if (r1 == 0) goto L34
            java.util.Date r0 = r6.getTime()
            r1.LIZIZ(r0)
        L34:
            return
        L35:
            r0 = 946656000000(0xdc69183800, double:4.677102080295E-312)
            r6.setTimeInMillis(r0)
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mobile.v3.ui.ChooseBirthDayDialogForLogin.setDefaultDate(java.lang.String):void");
    }

    public final void setDefaultDate(Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        DatePicker datePicker = get_picker();
        if (datePicker != null) {
            if (datePicker.d == null) {
                datePicker.d = Calendar.getInstance();
            }
            datePicker.d.setTime(date);
            int i = datePicker.d.get(1);
            datePicker.LIZ(datePicker.a, i, i);
            datePicker.a.LJFF(i);
            int i2 = datePicker.d.get(2) + 1;
            datePicker.LIZ(datePicker.b, i2, i2);
            datePicker.b.LJFF(i2);
            int i3 = datePicker.d.get(5);
            datePicker.LIZ(datePicker.c, i3, i3);
            datePicker.c.LJFF(i3);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ChooseBirthdayDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i8g);
        this.titleBarV2 = frameLayout;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.otm);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        this.confirmBtnV2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gk__res_0x7f0a2ec2);
        C10QB c10qb = C10QB.LIZIZ;
        c10qb.setConfirmTextColor(getContext(), this.confirmBtnV2);
        c10qb.setBirthdayPageTitle((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gmr));
        this.cancelBtnV2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gk6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i8f).setVisibility(8);
        Integer num = this.dialogStartYear;
        if (num != null) {
            setStartYear(num.intValue());
        }
        Calendar calendar = this.dialogEndDate;
        if (calendar != null) {
            setEndDate(calendar);
        }
        Calendar calendar2 = this.dialogStartDate;
        if (calendar2 != null) {
            setStartDate(calendar2);
        }
        Date date = this.dialogDefaultDate;
        if (date != null) {
            setDefaultDate(date);
        }
        DmtTextView dmtTextView = this.confirmBtnV2;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS53S0100000_16(this, 92));
        }
        DmtTextView dmtTextView2 = this.cancelBtnV2;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS40S0100000_2(this, 3191));
        }
    }
}
