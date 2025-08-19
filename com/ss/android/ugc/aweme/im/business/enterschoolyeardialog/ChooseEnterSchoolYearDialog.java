package com.ss.android.ugc.aweme.im.business.enterschoolyeardialog;

import X.C1361005Ef;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ChooseEnterSchoolYearDialog extends BottomSheetDialogFragment {
    public static final C1361005Ef Companion = new Object() { // from class: X.05Ef
    };
    public long DEFAULT_BIRTHDAY = 946656000000L;
    public View _cancelBtn;
    public View _confirmBtn;
    public YearPicker _picker;
    public String _selectedYer;
    public GregorianCalendar mOriginCalendar;
    public Function1<? super Integer, Unit> pickCallback;

    public final long getDEFAULT_BIRTHDAY() {
        return this.DEFAULT_BIRTHDAY;
    }

    public final Function1<Integer, Unit> getPickCallback() {
        return this.pickCallback;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.pickCallback = null;
    }

    public final void setDEFAULT_BIRTHDAY(long j) {
        this.DEFAULT_BIRTHDAY = j;
    }

    public final void setPickCallback(Function1<? super Integer, Unit> function1) {
        this.pickCallback = function1;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120886);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
        return dialogOnCreateDialog;
    }

    public final long timeToMillis(String mydate) {
        Intrinsics.checkNotNullParameter(mydate, "mydate");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy", Locale.CHINA);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        try {
            return simpleDateFormat.parse(mydate).getTime() / 1000;
        } catch (ParseException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.enterschoolyeardialog.cho10", "titmil1", "java/text/ParseException", ProfileManager.VERSION);
            return -1L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008b  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r7, android.os.Bundle r8) {
        /*
            r6 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            super.onViewCreated(r7, r8)
            android.view.View r2 = r6._confirmBtn
            if (r2 == 0) goto L16
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 2478(0x9ae, float:3.472E-42)
            r1.<init>(r6, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L16:
            android.view.View r2 = r6._cancelBtn
            if (r2 == 0) goto L24
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 2479(0x9af, float:3.474E-42)
            r1.<init>(r6, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L24:
            android.os.Bundle r1 = r6.getArguments()
            r5 = 0
            if (r1 == 0) goto L97
            java.lang.String r0 = "year"
            java.lang.String r0 = r1.getString(r0)
        L31:
            r6._selectedYer = r0
            com.ss.android.ugc.aweme.im.business.enterschoolyeardialog.YearPicker r1 = r6._picker
            if (r1 == 0) goto L3c
            r0 = 1900(0x76c, float:2.662E-42)
            r1.setStartYear(r0)
        L3c:
            com.ss.android.ugc.aweme.im.business.enterschoolyeardialog.YearPicker r1 = r6._picker
            if (r1 == 0) goto L47
            java.util.Calendar r0 = java.util.Calendar.getInstance()
            r1.setUpperBoundDate(r0)
        L47:
            java.util.GregorianCalendar r1 = new java.util.GregorianCalendar
            java.lang.String r0 = "GMT"
            java.util.TimeZone r0 = java.util.TimeZone.getTimeZone(r0)
            r1.<init>(r0)
            r6.mOriginCalendar = r1
            java.lang.String r0 = r6._selectedYer
            if (r0 == 0) goto L8b
            int r0 = r0.length()
            if (r0 == 0) goto L8b
            r0 = 0
            r1 = -1
            if (r0 != 0) goto L8b
            java.lang.String r0 = r6._selectedYer
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            long r3 = r6.timeToMillis(r0)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L8b
            java.util.GregorianCalendar r2 = r6.mOriginCalendar
            if (r2 == 0) goto L7b
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r3 = r3 * r0
            r2.setTimeInMillis(r3)
        L7b:
            com.ss.android.ugc.aweme.im.business.enterschoolyeardialog.YearPicker r1 = r6._picker
            if (r1 == 0) goto L8a
            java.util.GregorianCalendar r0 = r6.mOriginCalendar
            if (r0 == 0) goto L87
            java.util.Date r5 = r0.getTime()
        L87:
            r1.LIZIZ(r5)
        L8a:
            return
        L8b:
            java.util.GregorianCalendar r2 = r6.mOriginCalendar
            if (r2 == 0) goto L7b
            long r0 = java.lang.System.currentTimeMillis()
            r2.setTimeInMillis(r0)
            goto L7b
        L97:
            r0 = r5
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.enterschoolyeardialog.ChooseEnterSchoolYearDialog.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d17d1, viewGroup, false);
        this._picker = (YearPicker) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._5e4_res_0x7f0acbc6);
        this._confirmBtn = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ev__res_0x7f0a23e8);
        this._cancelBtn = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.c1o);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
