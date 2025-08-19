package com.ss.android.ugc.aweme.commercialize.views.bottomdialog;

import X.C1556340qUf;
import X.C2311111FRq;
import X.InterfaceC675050QTc;
import Y.ACListenerS53S0100000_16;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.views.bottomdialog.DatePickerDialog;
import com.ss.android.ugc.aweme.common.widget.datepicker.DatePicker;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;

/* loaded from: classes47.dex */
public final class DatePickerDialog extends AdBottomDialog {
    public static final C2311111FRq Companion = new Object() { // from class: X.1FRq
    };
    public InterfaceC675050QTc callback;
    public final Lazy mConfirmView$delegate;
    public final Lazy mDatePickerView$delegate;
    public final C1556340qUf params;

    @Override // com.ss.android.ugc.aweme.commercialize.views.bottomdialog.AdBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0b77;
    }

    public final InterfaceC675050QTc getCallback() {
        return this.callback;
    }

    public final C1556340qUf getParams() {
        return this.params;
    }

    private final AdBottomDialogConfirmView getMConfirmView() {
        return (AdBottomDialogConfirmView) this.mConfirmView$delegate.getValue();
    }

    public final DatePicker getMDatePickerView() {
        return (DatePicker) this.mDatePickerView$delegate.getValue();
    }

    private final void initViews() {
        DatePicker mDatePickerView = getMDatePickerView();
        if (mDatePickerView != null) {
            mDatePickerView.setStartYear(1900);
            mDatePickerView.setUpperBoundDate(Calendar.getInstance());
        }
        AdBottomDialogConfirmView mConfirmView = getMConfirmView();
        if (mConfirmView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mConfirmView, new ACListenerS53S0100000_16(this, 47));
            mConfirmView.setClickable(true);
        }
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, new DialogInterface.OnCancelListener() { // from class: X.0QTd
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                InterfaceC675050QTc callback = this.a.getCallback();
                if (callback != null) {
                    callback.onCanceled();
                }
            }
        });
    }

    public final void setCallback(InterfaceC675050QTc interfaceC675050QTc) {
        this.callback = interfaceC675050QTc;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.views.bottomdialog.AdBottomDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initViews();
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.1FRp
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                String str;
                long jCurrentTimeMillis;
                DatePicker mDatePickerView = this.a.getMDatePickerView();
                if (mDatePickerView != null) {
                    DatePickerDialog datePickerDialog = this.a;
                    C1556340qUf params = datePickerDialog.getParams();
                    if (params != null) {
                        str = params.LIZ;
                    } else {
                        str = null;
                    }
                    Long lTimeToMillis = datePickerDialog.timeToMillis(str);
                    if (lTimeToMillis != null) {
                        jCurrentTimeMillis = lTimeToMillis.longValue();
                    } else {
                        jCurrentTimeMillis = System.currentTimeMillis();
                    }
                    GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("GMT"));
                    gregorianCalendar.setTimeInMillis(jCurrentTimeMillis);
                    mDatePickerView.LIZIZ(gregorianCalendar.getTime());
                }
            }
        });
    }

    public final Long timeToMillis(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        try {
            return Long.valueOf(simpleDateFormat.parse(str).getTime());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.bot13.dat67", "titmil1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public DatePickerDialog(Context context, C1556340qUf c1556340qUf) {
        super(context);
        this.params = c1556340qUf;
        this.mDatePickerView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 195));
        this.mConfirmView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 194));
    }
}
