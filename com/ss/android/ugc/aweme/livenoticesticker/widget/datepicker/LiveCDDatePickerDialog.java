package com.ss.android.ugc.aweme.livenoticesticker.widget.datepicker;

import X.C0XNL;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C1CU1;
import X.C1CU3;
import X.C1CU6;
import X.C1CU7;
import X.C21324918Qq;
import X.C2235271CTy;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C443340HJx;
import X.C946530ad6;
import X.InterfaceC1357905Da;
import X.InterfaceC1399770mQ8;
import X.InterfaceC2235091CTg;
import Y.ACListenerS37S1100000_29;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS66S0100000_29;
import Y.AConsumerS116S0100000_29;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.livenoticesticker.widget.datepicker.LiveCDDatePickerDialog;
import com.ss.android.ugc.aweme.livenoticesticker.widget.datepicker.LiveCDNumberPicker;
import com.ss.android.ugc.aweme.livenoticesticker.widget.datepicker.LiveDatePicker;
import com.ss.android.ugc.aweme.livenoticesticker.widget.productnoticepicker.BuyInPicker;
import com.ss.android.ugc.aweme.livenoticesticker.widget.productnoticepicker.ProductNoticePickerDialog;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.LiveNoticeSettings;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.live.service.AppointmentList;
import com.ss.android.ugc.aweme.sticker.live.service.LiveNoticeEconomyRequest;
import com.ss.android.ugc.aweme.sticker.live.utils.LiveNoticeEconomyMobUtil;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes43.dex */
public final class LiveCDDatePickerDialog extends AppCompatDialog {
    public static final C1CU3 Companion = new Object() { // from class: X.1CU3
    };
    public C2235271CTy addProductFromShopEventSubscriber;
    public Disposable appointmentListDisposable;
    public InterfaceC1357905Da callback;
    public View content;
    public C946530ad6 currentDatePickerDialogData;
    public ShortVideoContext editModel;
    public C946530ad6 initDatePickerDialogData;
    public final long initLiveNoticeTime;
    public long lockLiveStartTime;
    public final Lazy mBuyInDatePickerView$delegate;
    public final Lazy mDatePickerView$delegate;
    public ProductNoticePickerDialog productNoticePickerDialog;
    public String xBridgeEventName;

    public final InterfaceC1357905Da getCallback() {
        return this.callback;
    }

    public final C946530ad6 getConfirmDatePickerDialogData() {
        return this.initDatePickerDialogData;
    }

    public final void destroyDisposable() {
        Disposable disposable = this.appointmentListDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    private final BuyInPicker getMBuyInDatePickerView() {
        return (BuyInPicker) this.mBuyInDatePickerView$delegate.getValue();
    }

    private final LiveDatePicker getMDatePickerView() {
        return (LiveDatePicker) this.mDatePickerView$delegate.getValue();
    }

    private final void mobShow() {
        CreativeMonitorExperiment.LJII("livesdk_live_announce_setting_show", AFLambdaS403S0000000_44.get$arr$(176));
    }

    private final void saveData() {
        C946530ad6 c946530ad6 = this.initDatePickerDialogData;
        C946530ad6 c946530ad62 = this.currentDatePickerDialogData;
        c946530ad6.LIZ = c946530ad62.LIZ;
        c946530ad6.LIZJ = c946530ad62.LIZJ;
        c946530ad6.LIZIZ(c946530ad62.LIZIZ);
        C946530ad6 c946530ad63 = this.initDatePickerDialogData;
        c946530ad63.LJFF = this.currentDatePickerDialogData.LJFF;
        c946530ad63.LIZLLL.clear();
        this.initDatePickerDialogData.LIZLLL.addAll(this.currentDatePickerDialogData.LIZLLL);
        this.initDatePickerDialogData.LJ.clear();
        this.initDatePickerDialogData.LJ.addAll(this.currentDatePickerDialogData.LJ);
    }

    public final void datePickerDialogConfirm() {
        String str;
        saveData();
        View viewFindViewById = findViewById(R.id.hd__res_0x7f0a33eb);
        if (viewFindViewById != null && viewFindViewById.getVisibility() == 0) {
            if (this.initDatePickerDialogData.LIZJ == 0) {
                str = "store";
            } else {
                str = "buyin";
            }
            LiveNoticeEconomyMobUtil.LJ(this.editModel, str);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        View viewFindViewById;
        INVOKESPECIAL_com_ss_android_ugc_aweme_livenoticesticker_widget_datepicker_LiveCDDatePickerDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        mobShow();
        View viewFindViewById2 = findViewById(R.id.hd_);
        if (viewFindViewById2 != null && viewFindViewById2.getVisibility() == 0 && (viewFindViewById = findViewById(R.id.hd6)) != null && viewFindViewById.getVisibility() == 0) {
            LiveNoticeEconomyMobUtil.LJIIJ(this.editModel);
        }
    }

    private final void initViews() throws Throwable {
        final LiveDatePicker mDatePickerView = getMDatePickerView();
        if (mDatePickerView != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(mDatePickerView.e, R.layout.__res_0x7f0d0340, mDatePickerView, true);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mDatePickerView, R.id.ri__res_0x7f0a740c);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type com.ss.android.ugc.aweme.livenoticesticker.widget.datepicker.LiveCDNumberPicker");
            mDatePickerView.b = (LiveCDNumberPicker) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mDatePickerView, R.id.kvm);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.livenoticesticker.widget.datepicker.LiveCDNumberPicker");
            mDatePickerView.c = (LiveCDNumberPicker) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mDatePickerView, R.id.rco);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.livenoticesticker.widget.datepicker.LiveCDNumberPicker");
            mDatePickerView.d = (LiveCDNumberPicker) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            mDatePickerView.a = gregorianCalendar;
            gregorianCalendar.setTimeInMillis(jCurrentTimeMillis);
            LiveCDNumberPicker liveCDNumberPicker = mDatePickerView.b;
            LiveCDNumberPicker liveCDNumberPicker2 = null;
            if (liveCDNumberPicker == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMonthDayPicker");
                liveCDNumberPicker = null;
            }
            Context context = mDatePickerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Calendar calendar = mDatePickerView.a;
            if (calendar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCalendar");
                calendar = null;
            }
            LiveCDNumberPicker.LJIIIIZZ(liveCDNumberPicker, new C21324918Qq(context, calendar));
            LiveCDNumberPicker liveCDNumberPicker3 = mDatePickerView.b;
            if (liveCDNumberPicker3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMonthDayPicker");
                liveCDNumberPicker3 = null;
            }
            liveCDNumberPicker3.setTextAlign(Paint.Align.CENTER);
            LiveCDNumberPicker liveCDNumberPicker4 = mDatePickerView.b;
            if (liveCDNumberPicker4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMonthDayPicker");
                liveCDNumberPicker4 = null;
            }
            Context context2 = mDatePickerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            liveCDNumberPicker4.setMaxWidth((int) ((UIUtils.getScreenWidth(mDatePickerView.getContext()) / 2.0f) - UIUtils.dip2Px(context2, 80.0f)));
            LiveCDNumberPicker liveCDNumberPicker5 = mDatePickerView.c;
            if (liveCDNumberPicker5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
                liveCDNumberPicker5 = null;
            }
            liveCDNumberPicker5.setTextAlign(Paint.Align.LEFT);
            LiveCDNumberPicker liveCDNumberPicker6 = mDatePickerView.d;
            if (liveCDNumberPicker6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
                liveCDNumberPicker6 = null;
            }
            liveCDNumberPicker6.setTextAlign(Paint.Align.LEFT);
            LiveCDNumberPicker liveCDNumberPicker7 = mDatePickerView.d;
            if (liveCDNumberPicker7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
                liveCDNumberPicker7 = null;
            }
            liveCDNumberPicker7.setMultiply(10);
            LiveCDNumberPicker liveCDNumberPicker8 = mDatePickerView.b;
            if (liveCDNumberPicker8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMonthDayPicker");
                liveCDNumberPicker8 = null;
            }
            LiveDatePicker.LIZ(6, liveCDNumberPicker8);
            LiveCDNumberPicker liveCDNumberPicker9 = mDatePickerView.c;
            if (liveCDNumberPicker9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
                liveCDNumberPicker9 = null;
            }
            LiveDatePicker.LIZ(23, liveCDNumberPicker9);
            LiveCDNumberPicker liveCDNumberPicker10 = mDatePickerView.d;
            if (liveCDNumberPicker10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
                liveCDNumberPicker10 = null;
            }
            LiveDatePicker.LIZ(5, liveCDNumberPicker10);
            LiveCDNumberPicker liveCDNumberPicker11 = mDatePickerView.b;
            if (liveCDNumberPicker11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMonthDayPicker");
                liveCDNumberPicker11 = null;
            }
            liveCDNumberPicker11.setOnValueChangedListener(new InterfaceC2235091CTg() { // from class: X.1CTx
                @Override // X.InterfaceC2235091CTg
                public final void LIZ(LiveCDNumberPicker picker, String oldVal, String newVal) {
                    C1CU0 c1cu0;
                    Intrinsics.checkNotNullParameter(picker, "picker");
                    Intrinsics.checkNotNullParameter(oldVal, "oldVal");
                    Intrinsics.checkNotNullParameter(newVal, "newVal");
                    mDatePickerView.LIZIZ();
                    LiveDatePicker liveDatePicker = mDatePickerView;
                    LiveCDNumberPicker liveCDNumberPicker12 = liveDatePicker.b;
                    LiveCDNumberPicker liveCDNumberPicker13 = null;
                    if (liveCDNumberPicker12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mMonthDayPicker");
                        liveCDNumberPicker12 = null;
                    }
                    int currentPosition = liveCDNumberPicker12.getCurrentPosition();
                    LiveCDNumberPicker liveCDNumberPicker14 = mDatePickerView.c;
                    if (liveCDNumberPicker14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
                        liveCDNumberPicker14 = null;
                    }
                    int currentPosition2 = liveCDNumberPicker14.getCurrentPosition();
                    LiveCDNumberPicker liveCDNumberPicker15 = mDatePickerView.d;
                    if (liveCDNumberPicker15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
                    } else {
                        liveCDNumberPicker13 = liveCDNumberPicker15;
                    }
                    int currentPosition3 = liveCDNumberPicker13.getCurrentPosition();
                    GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
                    gregorianCalendar2.setTimeInMillis(System.currentTimeMillis());
                    float f = ((((currentPosition * 24.0f) * 60.0f) + (currentPosition2 * 60.0f)) + (currentPosition3 * 10)) - ((gregorianCalendar2.get(11) * 60.0f) + gregorianCalendar2.get(12));
                    if (f > 0.0f) {
                        int i = (int) (f / 1440.0f);
                        float f2 = (int) (f - ((i * 24.0f) * 60.0f));
                        int i2 = (int) (f2 / 60.0f);
                        int i3 = (int) (f2 - (i2 * 60.0f));
                        GregorianCalendar gregorianCalendar3 = new GregorianCalendar();
                        gregorianCalendar3.setTimeInMillis(gregorianCalendar2.getTimeInMillis());
                        gregorianCalendar3.add(5, i);
                        gregorianCalendar3.add(11, i2);
                        gregorianCalendar3.add(12, i3);
                        c1cu0 = new C1CU0(String.valueOf(i), String.valueOf(i2), String.valueOf(i3), C18R1.LIZ(gregorianCalendar3.getTimeInMillis()));
                    } else {
                        c1cu0 = new C1CU0("0", "0", "0", C18R1.LIZ(gregorianCalendar2.getTimeInMillis()));
                    }
                    C1CU7 c1cu7 = liveDatePicker.f;
                    if (c1cu7 != null) {
                        c1cu7.LIZ(c1cu0.LIZLLL, c1cu0.LIZ, c1cu0.LIZIZ, c1cu0.LIZJ);
                    }
                }
            });
            LiveCDNumberPicker liveCDNumberPicker12 = mDatePickerView.c;
            if (liveCDNumberPicker12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
                liveCDNumberPicker12 = null;
            }
            liveCDNumberPicker12.setOnValueChangedListener(new InterfaceC2235091CTg() { // from class: X.1CTx
                @Override // X.InterfaceC2235091CTg
                public final void LIZ(LiveCDNumberPicker picker, String oldVal, String newVal) {
                    C1CU0 c1cu0;
                    Intrinsics.checkNotNullParameter(picker, "picker");
                    Intrinsics.checkNotNullParameter(oldVal, "oldVal");
                    Intrinsics.checkNotNullParameter(newVal, "newVal");
                    mDatePickerView.LIZIZ();
                    LiveDatePicker liveDatePicker = mDatePickerView;
                    LiveCDNumberPicker liveCDNumberPicker122 = liveDatePicker.b;
                    LiveCDNumberPicker liveCDNumberPicker13 = null;
                    if (liveCDNumberPicker122 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mMonthDayPicker");
                        liveCDNumberPicker122 = null;
                    }
                    int currentPosition = liveCDNumberPicker122.getCurrentPosition();
                    LiveCDNumberPicker liveCDNumberPicker14 = mDatePickerView.c;
                    if (liveCDNumberPicker14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
                        liveCDNumberPicker14 = null;
                    }
                    int currentPosition2 = liveCDNumberPicker14.getCurrentPosition();
                    LiveCDNumberPicker liveCDNumberPicker15 = mDatePickerView.d;
                    if (liveCDNumberPicker15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
                    } else {
                        liveCDNumberPicker13 = liveCDNumberPicker15;
                    }
                    int currentPosition3 = liveCDNumberPicker13.getCurrentPosition();
                    GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
                    gregorianCalendar2.setTimeInMillis(System.currentTimeMillis());
                    float f = ((((currentPosition * 24.0f) * 60.0f) + (currentPosition2 * 60.0f)) + (currentPosition3 * 10)) - ((gregorianCalendar2.get(11) * 60.0f) + gregorianCalendar2.get(12));
                    if (f > 0.0f) {
                        int i = (int) (f / 1440.0f);
                        float f2 = (int) (f - ((i * 24.0f) * 60.0f));
                        int i2 = (int) (f2 / 60.0f);
                        int i3 = (int) (f2 - (i2 * 60.0f));
                        GregorianCalendar gregorianCalendar3 = new GregorianCalendar();
                        gregorianCalendar3.setTimeInMillis(gregorianCalendar2.getTimeInMillis());
                        gregorianCalendar3.add(5, i);
                        gregorianCalendar3.add(11, i2);
                        gregorianCalendar3.add(12, i3);
                        c1cu0 = new C1CU0(String.valueOf(i), String.valueOf(i2), String.valueOf(i3), C18R1.LIZ(gregorianCalendar3.getTimeInMillis()));
                    } else {
                        c1cu0 = new C1CU0("0", "0", "0", C18R1.LIZ(gregorianCalendar2.getTimeInMillis()));
                    }
                    C1CU7 c1cu7 = liveDatePicker.f;
                    if (c1cu7 != null) {
                        c1cu7.LIZ(c1cu0.LIZLLL, c1cu0.LIZ, c1cu0.LIZIZ, c1cu0.LIZJ);
                    }
                }
            });
            LiveCDNumberPicker liveCDNumberPicker13 = mDatePickerView.d;
            if (liveCDNumberPicker13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
            } else {
                liveCDNumberPicker2 = liveCDNumberPicker13;
            }
            liveCDNumberPicker2.setOnValueChangedListener(new InterfaceC2235091CTg() { // from class: X.1CTx
                @Override // X.InterfaceC2235091CTg
                public final void LIZ(LiveCDNumberPicker picker, String oldVal, String newVal) {
                    C1CU0 c1cu0;
                    Intrinsics.checkNotNullParameter(picker, "picker");
                    Intrinsics.checkNotNullParameter(oldVal, "oldVal");
                    Intrinsics.checkNotNullParameter(newVal, "newVal");
                    mDatePickerView.LIZIZ();
                    LiveDatePicker liveDatePicker = mDatePickerView;
                    LiveCDNumberPicker liveCDNumberPicker122 = liveDatePicker.b;
                    LiveCDNumberPicker liveCDNumberPicker132 = null;
                    if (liveCDNumberPicker122 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mMonthDayPicker");
                        liveCDNumberPicker122 = null;
                    }
                    int currentPosition = liveCDNumberPicker122.getCurrentPosition();
                    LiveCDNumberPicker liveCDNumberPicker14 = mDatePickerView.c;
                    if (liveCDNumberPicker14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
                        liveCDNumberPicker14 = null;
                    }
                    int currentPosition2 = liveCDNumberPicker14.getCurrentPosition();
                    LiveCDNumberPicker liveCDNumberPicker15 = mDatePickerView.d;
                    if (liveCDNumberPicker15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
                    } else {
                        liveCDNumberPicker132 = liveCDNumberPicker15;
                    }
                    int currentPosition3 = liveCDNumberPicker132.getCurrentPosition();
                    GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
                    gregorianCalendar2.setTimeInMillis(System.currentTimeMillis());
                    float f = ((((currentPosition * 24.0f) * 60.0f) + (currentPosition2 * 60.0f)) + (currentPosition3 * 10)) - ((gregorianCalendar2.get(11) * 60.0f) + gregorianCalendar2.get(12));
                    if (f > 0.0f) {
                        int i = (int) (f / 1440.0f);
                        float f2 = (int) (f - ((i * 24.0f) * 60.0f));
                        int i2 = (int) (f2 / 60.0f);
                        int i3 = (int) (f2 - (i2 * 60.0f));
                        GregorianCalendar gregorianCalendar3 = new GregorianCalendar();
                        gregorianCalendar3.setTimeInMillis(gregorianCalendar2.getTimeInMillis());
                        gregorianCalendar3.add(5, i);
                        gregorianCalendar3.add(11, i2);
                        gregorianCalendar3.add(12, i3);
                        c1cu0 = new C1CU0(String.valueOf(i), String.valueOf(i2), String.valueOf(i3), C18R1.LIZ(gregorianCalendar3.getTimeInMillis()));
                    } else {
                        c1cu0 = new C1CU0("0", "0", "0", C18R1.LIZ(gregorianCalendar2.getTimeInMillis()));
                    }
                    C1CU7 c1cu7 = liveDatePicker.f;
                    if (c1cu7 != null) {
                        c1cu7.LIZ(c1cu0.LIZLLL, c1cu0.LIZ, c1cu0.LIZIZ, c1cu0.LIZJ);
                    }
                }
            });
        }
        LiveDatePicker mDatePickerView2 = getMDatePickerView();
        if (mDatePickerView2 != null) {
            mDatePickerView2.setSelectTimeMiles(this.initLiveNoticeTime);
        }
    }

    public final void initProductNoticeView() {
        View viewFindViewById = findViewById(R.id.hd_);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        BuyInPicker mBuyInDatePickerView = getMBuyInDatePickerView();
        if (mBuyInDatePickerView != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(mBuyInDatePickerView.e, R.layout.__res_0x7f0d0340, mBuyInDatePickerView, true);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mBuyInDatePickerView, R.id.ri__res_0x7f0a740c);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type com.ss.android.ugc.aweme.livenoticesticker.widget.datepicker.LiveCDNumberPicker");
            mBuyInDatePickerView.b = (LiveCDNumberPicker) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mBuyInDatePickerView, R.id.kvm);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.livenoticesticker.widget.datepicker.LiveCDNumberPicker");
            mBuyInDatePickerView.c = (LiveCDNumberPicker) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mBuyInDatePickerView, R.id.rco);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.livenoticesticker.widget.datepicker.LiveCDNumberPicker");
            mBuyInDatePickerView.d = (LiveCDNumberPicker) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            mBuyInDatePickerView.a = gregorianCalendar;
            gregorianCalendar.setTimeInMillis(jCurrentTimeMillis);
            LiveCDNumberPicker liveCDNumberPicker = mBuyInDatePickerView.b;
            LiveCDNumberPicker liveCDNumberPicker2 = null;
            if (liveCDNumberPicker == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMonthDayPicker");
                liveCDNumberPicker = null;
            }
            Context context = mBuyInDatePickerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Calendar calendar = mBuyInDatePickerView.a;
            if (calendar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCalendar");
                calendar = null;
            }
            LiveCDNumberPicker.LJIIIIZZ(liveCDNumberPicker, new C21324918Qq(context, calendar));
            LiveCDNumberPicker liveCDNumberPicker3 = mBuyInDatePickerView.b;
            if (liveCDNumberPicker3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMonthDayPicker");
                liveCDNumberPicker3 = null;
            }
            liveCDNumberPicker3.setTextAlign(Paint.Align.CENTER);
            LiveCDNumberPicker liveCDNumberPicker4 = mBuyInDatePickerView.b;
            if (liveCDNumberPicker4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMonthDayPicker");
                liveCDNumberPicker4 = null;
            }
            Context context2 = mBuyInDatePickerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            liveCDNumberPicker4.setMaxWidth((int) ((UIUtils.getScreenWidth(mBuyInDatePickerView.getContext()) / 2.0f) - UIUtils.dip2Px(context2, 80.0f)));
            LiveCDNumberPicker liveCDNumberPicker5 = mBuyInDatePickerView.c;
            if (liveCDNumberPicker5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
                liveCDNumberPicker5 = null;
            }
            liveCDNumberPicker5.setTextAlign(Paint.Align.LEFT);
            LiveCDNumberPicker liveCDNumberPicker6 = mBuyInDatePickerView.d;
            if (liveCDNumberPicker6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
                liveCDNumberPicker6 = null;
            }
            liveCDNumberPicker6.setTextAlign(Paint.Align.LEFT);
            LiveCDNumberPicker liveCDNumberPicker7 = mBuyInDatePickerView.d;
            if (liveCDNumberPicker7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
                liveCDNumberPicker7 = null;
            }
            liveCDNumberPicker7.setMultiply(1);
            LiveCDNumberPicker liveCDNumberPicker8 = mBuyInDatePickerView.b;
            if (liveCDNumberPicker8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMonthDayPicker");
                liveCDNumberPicker8 = null;
            }
            BuyInPicker.LIZ(6, liveCDNumberPicker8);
            LiveCDNumberPicker liveCDNumberPicker9 = mBuyInDatePickerView.c;
            if (liveCDNumberPicker9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHoursPicker");
                liveCDNumberPicker9 = null;
            }
            BuyInPicker.LIZ(23, liveCDNumberPicker9);
            LiveCDNumberPicker liveCDNumberPicker10 = mBuyInDatePickerView.d;
            if (liveCDNumberPicker10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMinutesPicker");
            } else {
                liveCDNumberPicker2 = liveCDNumberPicker10;
            }
            BuyInPicker.LIZ(59, liveCDNumberPicker2);
        }
        setEconomyUI(this.initDatePickerDialogData, true);
        View viewFindViewById2 = findViewById(R.id.hd5);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 3065));
        }
        View viewFindViewById3 = findViewById(R.id.xos);
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS66S0100000_29(this, 31));
        }
        View viewFindViewById4 = findViewById(R.id.a6f);
        if (viewFindViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById4, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.livenoticesticker.widget.datepicker.LiveCDDatePickerDialog.initProductNoticeView.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass3.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass3 anonymousClass3, final View view) {
                    anonymousClass3.getClass();
                    view.setBackgroundResource(R.drawable.__res_0x7f080c06);
                    LiveCDDatePickerDialog liveCDDatePickerDialog = LiveCDDatePickerDialog.this;
                    if (liveCDDatePickerDialog.productNoticePickerDialog == null) {
                        liveCDDatePickerDialog.productNoticePickerDialog = new ProductNoticePickerDialog(LiveCDDatePickerDialog.this.getContext());
                        final LiveCDDatePickerDialog liveCDDatePickerDialog2 = LiveCDDatePickerDialog.this;
                        ProductNoticePickerDialog productNoticePickerDialog = liveCDDatePickerDialog2.productNoticePickerDialog;
                        if (productNoticePickerDialog != null) {
                            AppointmentList appointmentList = new AppointmentList();
                            appointmentList.setAppointmentList(new ArrayList());
                            productNoticePickerDialog.setAppointmentList(appointmentList);
                            productNoticePickerDialog.setCallback(new InterfaceC1399770mQ8() { // from class: X.0mQB
                                @Override // X.InterfaceC1399770mQ8
                                public final void cancel() {
                                    View view2 = liveCDDatePickerDialog2.content;
                                    if (view2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
                                        view2 = null;
                                    }
                                    view2.setVisibility(0);
                                    view.setBackgroundResource(R.drawable.__res_0x7f080c04);
                                }

                                @Override // X.InterfaceC1399770mQ8
                                public final void LIZ(long j) {
                                    view.setBackgroundResource(R.drawable.__res_0x7f080c04);
                                    LiveCDDatePickerDialog liveCDDatePickerDialog3 = liveCDDatePickerDialog2;
                                    liveCDDatePickerDialog3.lockLiveStartTime = j;
                                    LiveNoticeEconomyMobUtil.LJI(liveCDDatePickerDialog3.editModel);
                                }
                            });
                            productNoticePickerDialog.setCancelable(false);
                            productNoticePickerDialog.setShortVideoContext(liveCDDatePickerDialog2.editModel);
                            C2235271CTy c2235271CTy = liveCDDatePickerDialog2.addProductFromShopEventSubscriber;
                            if (c2235271CTy != null) {
                                productNoticePickerDialog.setAddProductFromShopEventSubscriber(c2235271CTy);
                            }
                        }
                    }
                    Disposable disposable = LiveCDDatePickerDialog.this.appointmentListDisposable;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    LiveCDDatePickerDialog.this.appointmentListDisposable = ((LiveNoticeEconomyRequest.Api) new LiveNoticeEconomyRequest().LIZ.getValue()).getAppointmentList().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(LiveCDDatePickerDialog.this, 381), 94), new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(LiveCDDatePickerDialog.this, 382), 94));
                    LiveNoticeEconomyMobUtil.LIZJ(LiveCDDatePickerDialog.this.editModel, "buyin");
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + anonymousClass3.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.livenoticesticker.w.dat58.LiveCDDatePickerDialog$initProductNoticeView$3", "com_ss_android_ugc_aweme_livenoticesticker_widget_datepicker_LiveCDDatePickerDialog$initProductNoticeView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        LiveNoticeEconomyMobUtil.LJIIJ(this.editModel);
    }

    public final void setCallback(InterfaceC1357905Da interfaceC1357905Da) {
        this.callback = interfaceC1357905Da;
    }

    public final void setShortVideoContext(ShortVideoContext shortVideoContext) {
        this.editModel = shortVideoContext;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_livenoticesticker_widget_datepicker_LiveCDDatePickerDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AppCompatDialog appCompatDialog) {
        super.show();
        DialogLancet.injectIfEnable(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_livenoticesticker_widget_datepicker_LiveCDDatePickerDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_livenoticesticker_widget_datepicker_LiveCDDatePickerDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(appCompatDialog);
        C1254790ieI.LIZ(appCompatDialog);
    }

    public final void setDateChangedListener(C1CU7 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LiveDatePicker mDatePickerView = getMDatePickerView();
        if (mDatePickerView != null) {
            mDatePickerView.setDateChangedListener(listener);
        }
    }

    public final void setTime(long j) {
        LiveDatePicker mDatePickerView = getMDatePickerView();
        if (mDatePickerView != null) {
            mDatePickerView.setSelectTimeMiles(j);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_livenoticesticker_widget_datepicker_LiveCDDatePickerDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AppCompatDialog appCompatDialog) {
        Intrinsics.checkNotNull(appCompatDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(appCompatDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(appCompatDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_livenoticesticker_widget_datepicker_LiveCDDatePickerDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_livenoticesticker_widget_datepicker_LiveCDDatePickerDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AppCompatDialog appCompatDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_livenoticesticker_widget_datepicker_LiveCDDatePickerDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        } else {
            ModalEventMonitor.record(3, appCompatDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_livenoticesticker_widget_datepicker_LiveCDDatePickerDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_livenoticesticker_widget_datepicker_LiveCDDatePickerDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AppCompatDialog appCompatDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_livenoticesticker_widget_datepicker_LiveCDDatePickerDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(appCompatDialog);
        if (appCompatDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((appCompatDialog instanceof BottomSheetDialog) || (appCompatDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (appCompatDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(appCompatDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(appCompatDialog);
    }

    private final void setEconomyUIStatus(boolean z) {
        if (z) {
            View viewFindViewById = findViewById(R.id.hd6);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            View viewFindViewById2 = findViewById(R.id.hd__res_0x7f0a33eb);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(0);
                return;
            }
            return;
        }
        View viewFindViewById3 = findViewById(R.id.hd6);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
        }
        View viewFindViewById4 = findViewById(R.id.hd__res_0x7f0a33eb);
        if (viewFindViewById4 == null) {
            return;
        }
        viewFindViewById4.setVisibility(8);
    }

    public final void setInitDatePickerDialogDataFromDraft(C946530ad6 draftData) {
        Intrinsics.checkNotNullParameter(draftData, "draftData");
        C946530ad6 c946530ad6 = this.initDatePickerDialogData;
        c946530ad6.LIZ = draftData.LIZ;
        c946530ad6.LIZJ = draftData.LIZJ;
        c946530ad6.LIZIZ(draftData.LIZIZ);
        C946530ad6 c946530ad62 = this.initDatePickerDialogData;
        c946530ad62.LJFF = draftData.LJFF;
        c946530ad62.LIZLLL.clear();
        this.initDatePickerDialogData.LIZLLL.addAll(draftData.LIZLLL);
        this.initDatePickerDialogData.LJ.clear();
        this.initDatePickerDialogData.LJ.addAll(draftData.LJ);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_livenoticesticker_widget_datepicker_LiveCDDatePickerDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_livenoticesticker_widget_datepicker_LiveCDDatePickerDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(appCompatDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((appCompatDialog instanceof Dialog) && appCompatDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(appCompatDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
                c2252541CzJ.LJIIIIZZ(appCompatDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(appCompatDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(appCompatDialog));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
    
        if (r1 >= r3.getHeight()) goto L18;
     */
    @Override // android.app.Dialog, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = r6.getAction()
            r4 = 1
            if (r0 != r4) goto L53
            float r0 = r6.getX()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L49
            float r0 = r6.getY()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L49
            float r1 = r6.getX()
            android.view.View r0 = r5.content
            r3 = 0
            java.lang.String r2 = "content"
            if (r0 != 0) goto L2c
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r0 = r3
        L2c:
            int r0 = r0.getWidth()
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L49
            float r1 = r6.getY()
            android.view.View r0 = r5.content
            if (r0 != 0) goto L51
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
        L40:
            int r0 = r3.getHeight()
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L53
        L49:
            X.05Da r0 = r5.callback
            if (r0 == 0) goto L50
            r0.LIZ(r6)
        L50:
            return r4
        L51:
            r3 = r0
            goto L40
        L53:
            boolean r0 = super.dispatchTouchEvent(r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.livenoticesticker.widget.datepicker.LiveCDDatePickerDialog.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws Throwable {
        WindowManager.LayoutParams attributes;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d0342);
        View viewFindViewById = findViewById(R.id.root);
        Intrinsics.checkNotNull(viewFindViewById);
        this.content = viewFindViewById;
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
        }
        Window window2 = getWindow();
        if (window2 != null && (attributes = window2.getAttributes()) != null) {
            attributes.width = -1;
        }
        initViews();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._11i_res_0x7f0ab615), new ACListenerS40S0100000_2(this, 3066));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._11j_res_0x7f0ab616), new ACListenerS40S0100000_2(this, 3067));
        TextView textView = (TextView) findViewById(R.id.b_6_res_0x7f0a1341);
        View view = this.content;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
            view = null;
        }
        String string = view.getResources().getString(R.string.__res_0x7f110e62);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(LiveNoticeSettings.get())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (i == 4 && isShowing()) {
            InterfaceC1357905Da interfaceC1357905Da = this.callback;
            if (interfaceC1357905Da != null) {
                interfaceC1357905Da.cancel();
                return true;
            }
            return true;
        }
        return super.onKeyDown(i, event);
    }

    public final void setJsEventSubscriber(C2235271CTy jsEventSubscriber, String eventName) {
        Intrinsics.checkNotNullParameter(jsEventSubscriber, "jsEventSubscriber");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.addProductFromShopEventSubscriber = jsEventSubscriber;
        this.xBridgeEventName = eventName;
        jsEventSubscriber.c = new C1CU6() { // from class: X.1CTv
            @Override // X.C1CU6
            public final void LIZ(C2235281CTz param) {
                long jLongValue;
                int size;
                Long longOrNull;
                Long longOrNull2;
                Intrinsics.checkNotNullParameter(param, "param");
                C946530ad6 c946530ad6 = new C946530ad6(null);
                String strLIZ = param.LIZ();
                long jLongValue2 = 0;
                if (strLIZ != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZ)) != null) {
                    jLongValue = longOrNull2.longValue();
                } else {
                    jLongValue = 0;
                }
                c946530ad6.LIZJ = jLongValue;
                List<C1CU1> listLIZIZ = param.LIZIZ();
                if (listLIZIZ != null) {
                    size = listLIZIZ.size();
                } else {
                    size = 0;
                }
                String str = "";
                if (size < 3) {
                    c946530ad6.LIZ = false;
                    List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("", "", "");
                    Intrinsics.checkNotNullParameter(listMutableListOf, "<set-?>");
                    c946530ad6.LIZLLL = listMutableListOf;
                    c946530ad6.LJ.clear();
                    c946530ad6.LIZIZ = "";
                } else {
                    c946530ad6.LIZ = true;
                    List<C1CU1> listLIZIZ2 = param.LIZIZ();
                    if (listLIZIZ2 != null) {
                        this.LIZ.setCoverAndPromotions(c946530ad6, listLIZIZ2);
                    }
                    String strLIZJ = param.LIZJ();
                    if (strLIZJ != null) {
                        str = strLIZJ;
                    }
                    c946530ad6.LIZIZ = str;
                }
                String strLIZ2 = param.LIZ();
                if (strLIZ2 != null && !StringsKt__StringsKt.isBlank(strLIZ2)) {
                    String strLIZ3 = param.LIZ();
                    if (strLIZ3 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZ3)) != null) {
                        jLongValue2 = longOrNull.longValue();
                    }
                    c946530ad6.LIZJ = jLongValue2;
                    c946530ad6.LJFF = this.LIZ.lockLiveStartTime;
                } else {
                    c946530ad6.LIZJ = 0L;
                    c946530ad6.LJFF = 0L;
                }
                this.LIZ.setEconomyUI(c946530ad6, false);
            }
        };
        EventCenter.registerJsEventSubscriber(eventName, jsEventSubscriber);
    }

    public LiveCDDatePickerDialog(Context context, long j) {
        super(context, R.style.__res_0x7f1202f2);
        this.initLiveNoticeTime = j;
        this.mDatePickerView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 189));
        this.mBuyInDatePickerView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 188));
        this.xBridgeEventName = "";
        this.initDatePickerDialogData = new C946530ad6(null);
        this.currentDatePickerDialogData = new C946530ad6(null);
    }

    public final void setCoverAndPromotions(C946530ad6 c946530ad6, List<C1CU1> list) {
        long jLongValue;
        Long longOrNull;
        c946530ad6.LIZLLL.clear();
        c946530ad6.LJ.clear();
        if (list.size() < 3) {
            List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("", "", "");
            Intrinsics.checkNotNullParameter(listMutableListOf, "<set-?>");
            c946530ad6.LIZLLL = listMutableListOf;
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i < 3) {
                List<String> list2 = c946530ad6.LIZLLL;
                String strLIZ = list.get(i).LIZ();
                if (strLIZ == null) {
                    strLIZ = "";
                }
                list2.add(strLIZ);
            }
            List<Long> list3 = c946530ad6.LJ;
            String strLIZIZ = list.get(i).LIZIZ();
            if (strLIZIZ != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZIZ)) != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            list3.add(Long.valueOf(jLongValue));
        }
    }

    public final void setEconomyUI(C946530ad6 c946530ad6, boolean z) {
        String originSchema;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        C946530ad6 c946530ad62 = this.currentDatePickerDialogData;
        c946530ad62.LIZ = c946530ad6.LIZ;
        c946530ad62.LIZJ = c946530ad6.LIZJ;
        View view = null;
        String str6 = "";
        if (z) {
            originSchema = c946530ad6.LIZIZ;
        } else {
            originSchema = c946530ad6.LIZIZ;
            ShortVideoContext shortVideoContext = this.editModel;
            List<Long> promotionsIds = c946530ad6.LJ;
            Intrinsics.checkNotNullParameter(originSchema, "originSchema");
            Intrinsics.checkNotNullParameter(promotionsIds, "promotionsIds");
            HashMap map = (HashMap) LiveNoticeEconomyMobUtil.LIZIZ(Uri.parse(originSchema));
            if (map.containsKey("url")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C443340HJx.LIZ(originSchema));
                sb.append('?');
                String strRelease = StringBuilderCache.release(sb);
                if (shortVideoContext != null) {
                    str = shortVideoContext.C1;
                    str2 = shortVideoContext.F;
                } else {
                    str = null;
                    str2 = null;
                }
                String strLJIILJJIL = LiveNoticeEconomyMobUtil.LJIILJJIL(str, str2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((String) map.get("url"));
                String str7 = (String) map.get("url");
                if (str7 == null) {
                    str7 = "";
                }
                sb2.append(LiveNoticeEconomyMobUtil.LIZ(str7));
                map.put("url", StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append((String) map.get("url"));
                sb3.append(strLJIILJJIL);
                map.put("url", StringBuilderCache.release(sb3));
                for (Map.Entry entry : map.entrySet()) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strRelease);
                    sb4.append((String) entry.getKey());
                    sb4.append('=');
                    sb4.append(Uri.encode((String) entry.getValue()));
                    sb4.append('&');
                    strRelease = StringBuilderCache.release(sb4);
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(strRelease);
                sb5.append(LiveNoticeEconomyMobUtil.LJIILL(promotionsIds));
                originSchema = StringBuilderCache.release(sb5);
            }
        }
        c946530ad62.LIZIZ(originSchema);
        C946530ad6 c946530ad63 = this.currentDatePickerDialogData;
        c946530ad63.LJFF = c946530ad6.LJFF;
        c946530ad63.LIZLLL.clear();
        this.currentDatePickerDialogData.LIZLLL.addAll(c946530ad6.LIZLLL);
        this.currentDatePickerDialogData.LJ.clear();
        this.currentDatePickerDialogData.LJ.addAll(c946530ad6.LJ);
        View view2 = this.content;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
            view2 = null;
        }
        if (view2.getVisibility() == 4) {
            View view3 = this.content;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
            } else {
                view = view3;
            }
            view.setVisibility(0);
            ProductNoticePickerDialog productNoticePickerDialog = this.productNoticePickerDialog;
            if (productNoticePickerDialog != null) {
                productNoticePickerDialog.cancel();
            }
        }
        setEconomyUIStatus(this.currentDatePickerDialogData.LIZ);
        SmartImageView smartImageView = (SmartImageView) findViewById(R.id.hd7);
        if (smartImageView != null) {
            List<String> list = this.currentDatePickerDialogData.LIZLLL;
            if (list.size() <= 0) {
                str5 = "";
            } else {
                str5 = list.get(0);
            }
            smartImageView.display(new LightenImageRequestBuilder(str5).LIZ());
        }
        SmartImageView smartImageView2 = (SmartImageView) findViewById(R.id.hd9);
        if (smartImageView2 != null) {
            List<String> list2 = this.currentDatePickerDialogData.LIZLLL;
            if (1 >= list2.size()) {
                str4 = "";
            } else {
                str4 = list2.get(1);
            }
            smartImageView2.display(new LightenImageRequestBuilder(str4).LIZ());
        }
        SmartImageView smartImageView3 = (SmartImageView) findViewById(R.id.hd8);
        if (smartImageView3 != null) {
            List<String> list3 = this.currentDatePickerDialogData.LIZLLL;
            if (2 < list3.size()) {
                str6 = list3.get(2);
            }
            smartImageView3.display(new LightenImageRequestBuilder(str6).LIZ());
        }
        TextView textView = (TextView) findViewById(R.id.uuo);
        if (textView != null) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append('x');
            sb6.append(this.currentDatePickerDialogData.LJ.size());
            sb6.append(" 件商品");
            textView.setText(StringBuilderCache.release(sb6));
        }
        C946530ad6 c946530ad64 = this.currentDatePickerDialogData;
        if (c946530ad64.LIZJ == 0) {
            AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById(R.id.xos);
            if (appCompatTextView != null) {
                appCompatTextView.setBackgroundResource(R.drawable.__res_0x7f080c04);
            }
            BuyInPicker mBuyInDatePickerView = getMBuyInDatePickerView();
            if (mBuyInDatePickerView != null && mBuyInDatePickerView.getVisibility() == 0) {
                BuyInPicker mBuyInDatePickerView2 = getMBuyInDatePickerView();
                if (mBuyInDatePickerView2 != null) {
                    mBuyInDatePickerView2.setVisibility(8);
                }
                LiveDatePicker mDatePickerView = getMDatePickerView();
                if (mDatePickerView != null) {
                    mDatePickerView.setVisibility(0);
                }
                LiveDatePicker mDatePickerView2 = getMDatePickerView();
                if (mDatePickerView2 != null) {
                    mDatePickerView2.setSelectTimeMiles(this.initLiveNoticeTime);
                }
                InterfaceC1357905Da interfaceC1357905Da = this.callback;
                if (interfaceC1357905Da != null) {
                    interfaceC1357905Da.setTime(this.initLiveNoticeTime);
                }
            }
            str3 = "store";
        } else {
            if (c946530ad64.LJ.size() >= 3) {
                LiveDatePicker mDatePickerView3 = getMDatePickerView();
                if (mDatePickerView3 != null) {
                    mDatePickerView3.setVisibility(4);
                }
                BuyInPicker mBuyInDatePickerView3 = getMBuyInDatePickerView();
                if (mBuyInDatePickerView3 != null) {
                    mBuyInDatePickerView3.setVisibility(0);
                }
                BuyInPicker mBuyInDatePickerView4 = getMBuyInDatePickerView();
                if (mBuyInDatePickerView4 != null) {
                    mBuyInDatePickerView4.setSelectTimeMiles(this.currentDatePickerDialogData.LJFF);
                }
                InterfaceC1357905Da interfaceC1357905Da2 = this.callback;
                if (interfaceC1357905Da2 != null) {
                    interfaceC1357905Da2.setTime(this.currentDatePickerDialogData.LJFF);
                }
            }
            str3 = "buyin";
        }
        View viewFindViewById = findViewById(R.id.uu5);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS37S1100000_29(this, str3, 1));
        }
    }
}
