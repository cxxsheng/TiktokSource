package com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.livenotice.productnoticepicker;

import X.C1254790ieI;
import X.C1399820mQD;
import X.C1865307Ce;
import X.C18R0;
import X.C2235271CTy;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.InterfaceC1399780mQ9;
import X.InterfaceC2235081CTf;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS66S0100000_29;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.livenotice.datepicker.LiveCDNumberPicker;
import com.ss.android.ugc.aweme.sticker.live.service.AppointmentList;
import com.ss.android.ugc.aweme.sticker.live.service.ForecastItem;
import com.ss.android.ugc.aweme.sticker.live.utils.LiveNoticeEconomyMobUtil;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import java.util.GregorianCalendar;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ProductNoticePickerDialog extends AppCompatDialog {
    public AppointmentList appointmentList;
    public InterfaceC1399780mQ9 callback;
    public C1399820mQD dataHolder;
    public LiveCDNumberPicker productNoticePicker;
    public String xBridgeEventName;

    public final void setDataHolder(C1399820mQD c1399820mQD) {
    }

    public final InterfaceC1399780mQ9 getCallback() {
        return this.callback;
    }

    public final void backToLastDialog() {
        dismiss();
        InterfaceC1399780mQ9 interfaceC1399780mQ9 = this.callback;
        if (interfaceC1399780mQ9 != null) {
            interfaceC1399780mQ9.cancel();
        }
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_livenotice_productnoticepicker_ProductNoticePickerDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        initView();
        LiveNoticeEconomyMobUtil.LJIIIIZZ();
    }

    public final void initView() {
        int size;
        int size2;
        List<ForecastItem> appointmentList = this.appointmentList.getAppointmentList();
        if (appointmentList != null) {
            size = appointmentList.size();
        } else {
            size = 0;
        }
        if (size > 0) {
            View viewFindViewById = findViewById(R.id.hpc);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            View viewFindViewById2 = findViewById(R.id.uj5);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(0);
            }
            View viewFindViewById3 = findViewById(R.id.bmc);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(0);
            }
            View viewFindViewById4 = findViewById(R.id.b_6_res_0x7f0a1341);
            if (viewFindViewById4 != null) {
                viewFindViewById4.setVisibility(0);
            }
            LiveCDNumberPicker liveCDNumberPicker = (LiveCDNumberPicker) findViewById(R.id.bmc);
            this.productNoticePicker = liveCDNumberPicker;
            if (liveCDNumberPicker != null) {
                final Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                final AppointmentList appointmentList2 = this.appointmentList;
                LiveCDNumberPicker.LJIIIIZZ(liveCDNumberPicker, new C18R0(context, appointmentList2) { // from class: X.18Qy
                    public final AppointmentList LIZ;
                    public final int LIZIZ;

                    @Override // X.C18R0
                    public final void LIZJ(String vale) {
                        Intrinsics.checkNotNullParameter(vale, "vale");
                    }

                    @Override // X.C18R0
                    public final Integer LIZ() {
                        return Integer.valueOf(this.LIZIZ);
                    }

                    @Override // X.C18R0
                    public final Integer LIZIZ() {
                        return 0;
                    }

                    public static String LJ(int i) {
                        if (i < 10) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append('0');
                            sb.append(i);
                            return StringBuilderCache.release(sb);
                        }
                        return String.valueOf(i);
                    }

                    @Override // X.C18R0
                    public final String LIZLLL(int i) {
                        long liveStartTime;
                        int productCount;
                        ForecastItem forecastItem;
                        ForecastItem forecastItem2;
                        if (i <= this.LIZIZ && i >= 0) {
                            GregorianCalendar gregorianCalendar = new GregorianCalendar();
                            List<ForecastItem> appointmentList3 = this.LIZ.getAppointmentList();
                            if (appointmentList3 != null && (forecastItem2 = appointmentList3.get(i)) != null) {
                                liveStartTime = forecastItem2.getLiveStartTime();
                            } else {
                                liveStartTime = 0;
                            }
                            gregorianCalendar.setTimeInMillis(liveStartTime * 1000);
                            String strValueOf = String.valueOf(gregorianCalendar.get(1));
                            String strLJ = LJ(gregorianCalendar.get(2) + 1);
                            String strLJ2 = LJ(gregorianCalendar.get(5));
                            String strLJ3 = LJ(gregorianCalendar.get(11));
                            String strLJ4 = LJ(gregorianCalendar.get(12));
                            String strLJ5 = LJ(gregorianCalendar.get(13));
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strValueOf);
                            sb.append('/');
                            sb.append(strLJ);
                            sb.append('/');
                            sb.append(strLJ2);
                            sb.append("  ");
                            sb.append(strLJ3);
                            sb.append(':');
                            sb.append(strLJ4);
                            sb.append(':');
                            sb.append(strLJ5);
                            sb.append("  商品数");
                            List<ForecastItem> appointmentList4 = this.LIZ.getAppointmentList();
                            if (appointmentList4 != null && (forecastItem = appointmentList4.get(i)) != null) {
                                productCount = forecastItem.getProductCount();
                            } else {
                                productCount = 0;
                            }
                            sb.append(productCount);
                            return StringBuilderCache.release(sb);
                        }
                        return "";
                    }

                    {
                        int size3;
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(appointmentList2, "appointmentList");
                        this.LIZ = appointmentList2;
                        List<ForecastItem> appointmentList3 = appointmentList2.getAppointmentList();
                        if (appointmentList3 != null) {
                            size3 = appointmentList3.size();
                        } else {
                            size3 = 1;
                        }
                        this.LIZIZ = size3 - 1;
                    }
                });
            }
            LiveCDNumberPicker liveCDNumberPicker2 = this.productNoticePicker;
            if (liveCDNumberPicker2 != null) {
                liveCDNumberPicker2.setTextAlign(Paint.Align.CENTER);
            }
            List<ForecastItem> appointmentList3 = this.appointmentList.getAppointmentList();
            if (appointmentList3 != null) {
                size2 = appointmentList3.size();
            } else {
                size2 = 1;
            }
            initCommonPicker(0, size2 - 1, 5, this.productNoticePicker);
            View viewFindViewById5 = findViewById(R.id.uj5);
            if (viewFindViewById5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById5, null);
            }
            View viewFindViewById6 = findViewById(R.id.uj5);
            if (viewFindViewById6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById6, new ACListenerS66S0100000_29(this, 45));
            }
        } else {
            View viewFindViewById7 = findViewById(R.id.hpc);
            if (viewFindViewById7 != null) {
                viewFindViewById7.setVisibility(0);
            }
            View viewFindViewById8 = findViewById(R.id.uj5);
            if (viewFindViewById8 != null) {
                viewFindViewById8.setVisibility(8);
            }
            View viewFindViewById9 = findViewById(R.id.bmc);
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(8);
            }
            View viewFindViewById10 = findViewById(R.id.b_6_res_0x7f0a1341);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(8);
            }
        }
        View viewFindViewById11 = findViewById(R.id.a6g);
        if (viewFindViewById11 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById11, null);
        }
        View viewFindViewById12 = findViewById(R.id.a6g);
        if (viewFindViewById12 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById12, new ACListenerS40S0100000_2(this, 3916));
        }
    }

    public final void setCallback(InterfaceC1399780mQ9 interfaceC1399780mQ9) {
        this.callback = interfaceC1399780mQ9;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_livenotice_productnoticepicker_ProductNoticePickerDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AppCompatDialog appCompatDialog) {
        super.show();
        DialogLancet.injectIfEnable(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_livenotice_productnoticepicker_ProductNoticePickerDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_livenotice_productnoticepicker_ProductNoticePickerDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(appCompatDialog);
        C1254790ieI.LIZ(appCompatDialog);
    }

    public final void setAppointmentList(AppointmentList appointmentList) {
        Intrinsics.checkNotNullParameter(appointmentList, "appointmentList");
        this.appointmentList = appointmentList;
    }

    public ProductNoticePickerDialog(Context context) {
        super(context, R.style.__res_0x7f1202f2);
        this.appointmentList = new AppointmentList();
        this.xBridgeEventName = "";
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_livenotice_productnoticepicker_ProductNoticePickerDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AppCompatDialog appCompatDialog) {
        Intrinsics.checkNotNull(appCompatDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(appCompatDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(appCompatDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_livenotice_productnoticepicker_ProductNoticePickerDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_livenotice_productnoticepicker_ProductNoticePickerDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AppCompatDialog appCompatDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_livenotice_productnoticepicker_ProductNoticePickerDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        } else {
            ModalEventMonitor.record(3, appCompatDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_livenotice_productnoticepicker_ProductNoticePickerDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d032c);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
        }
        initView();
    }

    public final void setAddProductFromShopEventSubscriber(C2235271CTy eventSubscriber) {
        Intrinsics.checkNotNullParameter(eventSubscriber, "eventSubscriber");
        this.xBridgeEventName = eventSubscriber.a;
        eventSubscriber.d = new InterfaceC2235081CTf() { // from class: X.1CTe
            @Override // X.InterfaceC2235081CTf
            public final void LIZ() {
                this.LIZ.backToLastDialog();
            }
        };
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_livenotice_productnoticepicker_ProductNoticePickerDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AppCompatDialog appCompatDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_livenotice_productnoticepicker_ProductNoticePickerDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(appCompatDialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_livenotice_productnoticepicker_ProductNoticePickerDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_livenotice_productnoticepicker_ProductNoticePickerDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(appCompatDialog);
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

    private final void initCommonPicker(int i, int i2, int i3, LiveCDNumberPicker liveCDNumberPicker) {
        if (liveCDNumberPicker != null) {
            liveCDNumberPicker.setMinValue(i);
            liveCDNumberPicker.setMaxValue(i2);
            liveCDNumberPicker.setPickerItemCount(i3);
            liveCDNumberPicker.setWrapSelectorWheel(false);
            liveCDNumberPicker.setSelectedTextColor(R.color.__res_0x7f061c13);
            liveCDNumberPicker.setUnselectedTextColor(R.color.__res_0x7f061c15);
            liveCDNumberPicker.LJI();
        }
    }
}
