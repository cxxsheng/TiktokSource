package com.ss.android.ugc.aweme.luckycat.ui;

import X.AbstractC1141970fiK;
import X.AbstractC1142050fiS;
import X.C0WJ2;
import X.C1142530fjE;
import X.C1143180fkH;
import X.C1143210fkK;
import X.C1143350fkY;
import Y.ACListenerS50S0100000_13;
import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.BaseBinderDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ViewType;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.goldbooster_api.GoldBoosterDialogDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopKey;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopType;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.PolarisUtilsKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class NoGoldItemDialog extends BaseBinderDialog<C1143210fkK> implements DialogInterface.OnShowListener {
    public static final C1143350fkY Companion = new Object() { // from class: X.0fkY
    };
    public final Activity ctx;
    public C1143210fkK data;
    public final C0WJ2 mDialogInfo;
    public final IGoldBoosterDialog mIGoldBoosterDialog;
    public AbstractC1141970fiK<C1143210fkK> viewBinder;

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ss.android.ugc.aweme.BaseBinderDialog
    public C1143210fkK getData() {
        return this.data;
    }

    public final IGoldBoosterDialog getMIGoldBoosterDialog() {
        return this.mIGoldBoosterDialog;
    }

    @Override // com.ss.android.ugc.aweme.BaseBinderDialog
    public AbstractC1141970fiK<C1143210fkK> getViewBinder() {
        return this.viewBinder;
    }

    private final boolean isViewValid() {
        return !this.ctx.isFinishing();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        PolarisUtilsKt.LIZ(new ALambdaS856S0100000_25(this, 229));
    }

    public final void onRealDismiss() {
        AbstractC1141970fiK<C1143210fkK> viewBinder = getViewBinder();
        if (viewBinder != null) {
            viewBinder.LIZLLL(this);
        }
        super.dismiss();
    }

    @Override // com.ss.android.ugc.aweme.BaseBinderDialog
    public void setData(C1143210fkK c1143210fkK) {
        this.data = c1143210fkK;
    }

    @Override // com.ss.android.ugc.aweme.BaseBinderDialog
    public void setViewBinder(AbstractC1141970fiK<C1143210fkK> abstractC1141970fiK) {
        this.viewBinder = abstractC1141970fiK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoGoldItemDialog(Activity ctx) {
        super(ctx, R.style.__res_0x7f120830);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.ctx = ctx;
        this.viewBinder = new AbstractC1142050fiS<C1143210fkK>(this) { // from class: X.0fiT
            @Override // X.AbstractC1141970fiK
            public final /* bridge */ /* synthetic */ void LIZ(Object obj) {
            }

            @Override // X.AbstractC1141970fiK
            public final void LIZLLL(DialogInterface dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                new AbstractC1141970fiK<T>(this) { // from class: X.0fiS
                    @Override // X.AbstractC1141970fiK
                    public final void LJFF() {
                        this.LIZ.setContentView(R.layout.__res_0x7f0d1484);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "dialog");
                    }

                    @Override // X.AbstractC1141970fiK
                    public final View LIZJ(ViewType type) {
                        View viewLIZIZ;
                        Intrinsics.checkNotNullParameter(type, "type");
                        if (type == C1142530fjE.LJ) {
                            View viewLIZIZ2 = LIZIZ();
                            if (viewLIZIZ2 == null) {
                                return null;
                            }
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ2, R.id.dan);
                        }
                        if (type == C1142530fjE.LIZLLL) {
                            View viewLIZIZ3 = LIZIZ();
                            if (viewLIZIZ3 == null) {
                                return null;
                            }
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ3, R.id.dan);
                        }
                        if (type == C1142530fjE.LIZ) {
                            View viewLIZIZ4 = LIZIZ();
                            if (viewLIZIZ4 == null) {
                                return null;
                            }
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ4, R.id.dap);
                        }
                        if (type == C1142530fjE.LIZJ) {
                            View viewLIZIZ5 = LIZIZ();
                            if (viewLIZIZ5 == null) {
                                return null;
                            }
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ5, R.id.mpm);
                        }
                        if (type != C1142530fjE.LIZIZ || (viewLIZIZ = LIZIZ()) == null) {
                            return null;
                        }
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id._10m_res_0x7f0ab5f1);
                    }
                };
                Intrinsics.checkNotNullParameter(this, "dialog");
            }
        };
        IGoldBoosterDialog iGoldBoosterDialogLIZ = GoldBoosterDialogDowngradeImpl.LIZ();
        Intrinsics.checkNotNullExpressionValue(iGoldBoosterDialogLIZ, "getService(...)");
        this.mIGoldBoosterDialog = iGoldBoosterDialogLIZ;
        this.mDialogInfo = new C0WJ2(PopType.POP_TYPE_NATIVE, PopKey.NO_GOLD_ITEM.getValue(), -1);
    }

    public final void mocEvent(String str) {
        JSONObject jSONObject = new JSONObject();
        C1143210fkK data = getData();
        JsonElement jsonElementLJFF = null;
        if (data != null) {
            jsonElementLJFF = data.LJFF();
        }
        if ((jsonElementLJFF instanceof JsonObject) && jsonElementLJFF != null) {
            jSONObject = FastJSONObject.LIZIZ(jsonElementLJFF);
            Intrinsics.checkNotNullExpressionValue(jSONObject, "jsonElementToJSONObject(...)");
        }
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.luckycat.ui.NoGoldItemDialog", "com.ss.android.ugc.aweme.luckycat.ui.NoGoldItemDialog", "mocEvent", "(Ljava/lang/String;)V", "0");
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
        C1143180fkH c1143180fkHLJ;
        String strLIZJ;
        if (!isViewValid()) {
            this.mIGoldBoosterDialog.mobShowFailureEvent("Activity is finish", this.mDialogInfo, false);
            return;
        }
        C1143210fkK data = getData();
        if (data != null && (c1143180fkHLJ = data.LJ()) != null && (strLIZJ = c1143180fkHLJ.LIZJ()) != null) {
            mocEvent(strLIZJ);
        }
        this.mIGoldBoosterDialog.mobShowSuccessEvent(this.mDialogInfo, 0, false);
        AbstractC1141970fiK<C1143210fkK> viewBinder = getViewBinder();
        if (viewBinder != null) {
            viewBinder.LJ(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.BaseBinderDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mIGoldBoosterDialog.mobTriggerEvent(null, this.mDialogInfo, false);
        View view = view(C1142530fjE.LIZIZ);
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS50S0100000_13(this, 206));
        }
        View view2 = view(C1142530fjE.LIZJ);
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS50S0100000_13(this, 207));
        }
        setCanceledOnTouchOutside(false);
        View view3 = view(C1142530fjE.LIZ);
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new View.OnClickListener() { // from class: X.04gz
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    ViewEventTracker.onViewClick(view4);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view4);
                    } else {
                        OperateMonitor.onClick(view4, ViewOnClickListenerC1206204gz.class.getName());
                        LIZ(this, view4);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1206204gz viewOnClickListenerC1206204gz, View view4) {
                    String simpleName;
                    viewOnClickListenerC1206204gz.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1206204gz.toString());
                            sb.append(',');
                            if (view4 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view4.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lu.ui.NoGoldItemDialog$onCreate$3", "com_ss_android_ugc_aweme_luckycat_ui_NoGoldItemDialog$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        View view4 = view(C1142530fjE.LJ);
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS50S0100000_13(this, 208));
        }
        setOnShowListener(this);
    }
}
