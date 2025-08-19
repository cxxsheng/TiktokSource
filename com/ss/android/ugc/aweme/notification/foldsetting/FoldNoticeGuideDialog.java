package com.ss.android.ugc.aweme.notification.foldsetting;

import X.C05JK;
import X.C0XNL;
import X.C1254790ieI;
import X.C1475705jM;
import X.C158S;
import X.C1849320y7D;
import X.C1865307Ce;
import X.C1866710yZG;
import X.C2227308hI;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C298100BfZ;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS90S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.Callback;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class FoldNoticeGuideDialog extends AppCompatDialog {
    public static final C298100BfZ Companion = new Object() { // from class: X.0BfZ
    };
    public FoldGuideAdapter adapter;
    public final Callback<Boolean> callback;
    public Set<Integer> checkedGroup;
    public final C1475705jM foldInfo;

    public final Callback<Boolean> getCallback() {
        return this.callback;
    }

    public final C1475705jM getFoldInfo() {
        return this.foldInfo;
    }

    private final void initListener() {
        setCanceledOnTouchOutside(false);
        setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0BfY
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return i == 4;
            }
        });
    }

    private final void initEvent() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.iv_close), new ACListenerS40S0100000_2(this, 3263));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.zjx), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.notification.foldsetting.FoldNoticeGuideDialog.initEvent.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass2.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass2 anonymousClass2, View view) throws JSONException {
                String simpleName;
                FoldNoticeGuideDialog.this.dismiss();
                StringBuilder sb = new StringBuilder();
                sb.append("[");
                if (FoldNoticeGuideDialog.this.checkedGroup.isEmpty()) {
                    sb.append("]");
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJIL(0, "fold_cnt");
                    c1849320y7D.LJJIFFI("fold_list", sb.toString());
                    C1866710yZG.LJFF("fold_notice_popup_confirm", c1849320y7D.builder());
                } else {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("fold_type", 1);
                    jSONObject.put("fold_groups", new JSONArray((Collection) FoldNoticeGuideDialog.this.checkedGroup));
                    C158S.b.dispatchActionByFoldNotice("fold", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(FoldNoticeGuideDialog.this, 304), 92), new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(FoldNoticeGuideDialog.this, 305), 92));
                    List<C05JK> listLIZJ = FoldNoticeGuideDialog.this.getFoldInfo().LIZJ();
                    if (listLIZJ != null) {
                        FoldNoticeGuideDialog foldNoticeGuideDialog = FoldNoticeGuideDialog.this;
                        for (C05JK c05jk : listLIZJ) {
                            if (foldNoticeGuideDialog.checkedGroup.contains(Integer.valueOf(c05jk.LIZ()))) {
                                sb.append("'");
                                sb.append(c05jk.LIZJ());
                                sb.append("',");
                            }
                        }
                    }
                    sb.deleteCharAt(sb.length() - 1);
                    sb.append("]");
                    C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D2.LJIL(FoldNoticeGuideDialog.this.checkedGroup.size(), "fold_cnt");
                    c1849320y7D2.LJJIFFI("fold_list", sb.toString());
                    C1866710yZG.LJFF("fold_notice_popup_confirm", c1849320y7D2.builder());
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(anonymousClass2.toString());
                        sb2.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.fol50.FoldNoticeGuideDialog$initEvent$2", "com_ss_android_ugc_aweme_notification_foldsetting_FoldNoticeGuideDialog$initEvent$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_notification_foldsetting_FoldNoticeGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        this.callback.run(Boolean.TRUE);
        List<C05JK> listLIZJ = this.foldInfo.LIZJ();
        if (listLIZJ != null) {
            StringBuilder sb = new StringBuilder("[");
            int size = listLIZJ.size();
            for (int i = 0; i < size; i++) {
                sb.append("'");
                sb.append(listLIZJ.get(i).LIZJ());
                sb.append("'");
                if (i != listLIZJ.size() - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            sb.append("]");
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIL(listLIZJ.size(), "fold_cnt");
            c1849320y7D.LJJIFFI("fold_list", sb.toString());
            C1866710yZG.LJFF("fold_notice_popup_show", c1849320y7D.builder());
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_notification_foldsetting_FoldNoticeGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AppCompatDialog appCompatDialog) {
        super.show();
        DialogLancet.injectIfEnable(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_notification_foldsetting_FoldNoticeGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_notification_foldsetting_FoldNoticeGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(appCompatDialog);
        C1254790ieI.LIZ(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_notification_foldsetting_FoldNoticeGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AppCompatDialog appCompatDialog) {
        Intrinsics.checkNotNull(appCompatDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(appCompatDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(appCompatDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_notification_foldsetting_FoldNoticeGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_notification_foldsetting_FoldNoticeGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AppCompatDialog appCompatDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_notification_foldsetting_FoldNoticeGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        } else {
            ModalEventMonitor.record(3, appCompatDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_notification_foldsetting_FoldNoticeGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_notification_foldsetting_FoldNoticeGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AppCompatDialog appCompatDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_notification_foldsetting_FoldNoticeGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(appCompatDialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_notification_foldsetting_FoldNoticeGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_notification_foldsetting_FoldNoticeGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(appCompatDialog);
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

    private final void initData(C1475705jM c1475705jM) {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(c1475705jM.LIZ()));
        lightenImageRequestBuilderLoad.callerId("FoldNoticeGuideDialogicon");
        lightenImageRequestBuilderLoad.into((ISmartImageView) findViewById(R.id.j7v));
        lightenImageRequestBuilderLoad.display();
        if (c1475705jM.LIZJ() != null) {
            List<C05JK> listLIZJ = c1475705jM.LIZJ();
            Intrinsics.checkNotNull(listLIZJ);
            Iterator<T> it = listLIZJ.iterator();
            while (it.hasNext()) {
                this.checkedGroup.add(Integer.valueOf(((C05JK) it.next()).LIZ()));
            }
            RecyclerView recyclerView = (RecyclerView) findViewById(R.id.ja__res_0x7f0a4001);
            List<C05JK> listLIZJ2 = c1475705jM.LIZJ();
            Intrinsics.checkNotNull(listLIZJ2);
            FoldGuideAdapter foldGuideAdapter = new FoldGuideAdapter(listLIZJ2, this.checkedGroup);
            this.adapter = foldGuideAdapter;
            recyclerView.setAdapter(foldGuideAdapter);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
            linearLayoutManager.setOrientation(1);
            recyclerView.setLayoutManager(linearLayoutManager);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.__res_0x7f0d04eb);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setLayout(-1, -2);
            window2.setGravity(80);
            WindowManager.LayoutParams attributes = window2.getAttributes();
            attributes.gravity = 80;
            window2.setAttributes(attributes);
        }
        initListener();
        initEvent();
        initData(this.foldInfo);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoldNoticeGuideDialog(Context context, C1475705jM foldInfo, Callback<Boolean> callback) {
        super(context, R.style.__res_0x7f120663);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(foldInfo, "foldInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.foldInfo = foldInfo;
        this.callback = callback;
        this.checkedGroup = new LinkedHashSet();
    }
}
