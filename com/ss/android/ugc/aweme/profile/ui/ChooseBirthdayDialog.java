package com.ss.android.ugc.aweme.profile.ui;

import X.C10QB;
import X.C819490Vya;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import com.GlobalProxyLancet;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.datepicker.DatePicker;
import java.util.GregorianCalendar;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class ChooseBirthdayDialog extends BottomSheetDialogFragment {
    public static final C819490Vya Companion = new Object() { // from class: X.0Vya
    };
    public String _birthday;
    public SwitchCompat _birthdayHideLevelSwitch;
    public View _confirmBtn;
    public boolean _isBirthdayHidden;
    public DatePicker _picker;
    public GregorianCalendar mOriginCalendar;
    public Function4<? super Boolean, ? super Integer, ? super Integer, ? super Integer, Unit> pickCallback;

    public final Function4<Boolean, Integer, Integer, Integer, Unit> getPickCallback() {
        return this.pickCallback;
    }

    public final DatePicker get_picker() {
        return this._picker;
    }

    public ChooseBirthdayDialog() {
        this._birthday = "";
    }

    public final void setPickCallback(Function4<? super Boolean, ? super Integer, ? super Integer, ? super Integer, Unit> function4) {
        this.pickCallback = function4;
    }

    public final void set_picker(DatePicker datePicker) {
        this._picker = datePicker;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120a2b);
    }

    public ChooseBirthdayDialog(boolean z, String str) {
        this._isBirthdayHidden = z;
        this._birthday = str;
    }

    @JvmStatic
    public static final ChooseBirthdayDialog newInstance(boolean z, String str) {
        Companion.getClass();
        return new ChooseBirthdayDialog(z, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0098  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r6, android.os.Bundle r7) {
        /*
            r5 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            super.onViewCreated(r6, r7)
            androidx.appcompat.widget.SwitchCompat r0 = r5._birthdayHideLevelSwitch
            java.lang.String r1 = ""
            if (r0 == 0) goto L11
            r0.setTextOff(r1)
        L11:
            androidx.appcompat.widget.SwitchCompat r0 = r5._birthdayHideLevelSwitch
            if (r0 == 0) goto L18
            r0.setTextOn(r1)
        L18:
            androidx.appcompat.widget.SwitchCompat r1 = r5._birthdayHideLevelSwitch
            if (r1 == 0) goto L24
            X.0VyZ r0 = new X.0VyZ
            r0.<init>()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(r1, r0)
        L24:
            android.view.View r2 = r5._confirmBtn
            if (r2 == 0) goto L32
            Y.ACListenerS53S0100000_16 r1 = new Y.ACListenerS53S0100000_16
            r0 = 97
            r1.<init>(r5, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L32:
            com.ss.android.ugc.aweme.common.widget.datepicker.DatePicker r1 = r5._picker
            if (r1 == 0) goto L3b
            r0 = 1900(0x76c, float:2.662E-42)
            r1.setStartYear(r0)
        L3b:
            com.ss.android.ugc.aweme.common.widget.datepicker.DatePicker r1 = r5._picker
            if (r1 == 0) goto L46
            java.util.Calendar r0 = java.util.Calendar.getInstance()
            r1.setUpperBoundDate(r0)
        L46:
            androidx.appcompat.widget.SwitchCompat r1 = r5._birthdayHideLevelSwitch
            if (r1 == 0) goto L4f
            boolean r0 = r5._isBirthdayHidden
            r1.setChecked(r0)
        L4f:
            java.util.GregorianCalendar r1 = new java.util.GregorianCalendar
            java.lang.String r0 = "GMT"
            java.util.TimeZone r0 = java.util.TimeZone.getTimeZone(r0)
            r1.<init>(r0)
            r5.mOriginCalendar = r1
            java.lang.String r0 = r5._birthday
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r1 = -1
            if (r0 != 0) goto L98
            java.lang.String r0 = r5._birthday
            long r3 = X.C207520162h.LJIIIIZZ(r0)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L98
            java.util.GregorianCalendar r2 = r5.mOriginCalendar
            if (r2 == 0) goto L7b
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r3 = r3 * r0
            r2.setTimeInMillis(r3)
        L7b:
            com.ss.android.ugc.aweme.common.widget.datepicker.DatePicker r1 = r5._picker
            if (r1 == 0) goto L8a
            java.util.GregorianCalendar r0 = r5.mOriginCalendar
            if (r0 == 0) goto L96
            java.util.Date r0 = r0.getTime()
        L87:
            r1.LIZIZ(r0)
        L8a:
            com.ss.android.ugc.aweme.common.widget.datepicker.DatePicker r1 = r5._picker
            if (r1 == 0) goto L95
            boolean r0 = r5._isBirthdayHidden
            r0 = r0 ^ 1
            r1.setEnabled(r0)
        L95:
            return
        L96:
            r0 = 0
            goto L87
        L98:
            java.util.GregorianCalendar r2 = r5.mOriginCalendar
            if (r2 == 0) goto L7b
            r0 = 946656000000(0xdc69183800, double:4.677102080295E-312)
            r2.setTimeInMillis(r0)
            goto L7b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.ChooseBirthdayDialog.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        TextView textView;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2a51, viewGroup, false);
        this._picker = (DatePicker) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.gf0);
        this._confirmBtn = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.d5y);
        C10QB c10qb = C10QB.LIZIZ;
        Context context = getContext();
        View view = this._confirmBtn;
        if (view instanceof TextView) {
            textView = (TextView) view;
        } else {
            textView = null;
        }
        c10qb.setConfirmTextColor(context, textView);
        this._birthdayHideLevelSwitch = (SwitchCompat) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.znn);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
