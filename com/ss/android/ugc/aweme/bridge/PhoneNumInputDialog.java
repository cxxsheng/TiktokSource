package com.ss.android.ugc.aweme.bridge;

import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C811770Vm8;
import X.C811830VmE;
import Y.ACListenerS50S0100000_13;
import Y.AContinuationS668S0100000_19;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class PhoneNumInputDialog extends AppCompatDialog {
    public static final C811830VmE Companion = new Object() { // from class: X.0VmE
    };
    public C811770Vm8 builder;
    public boolean hasInput;
    public View rootView;

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        KeyboardUtils.dismissKeyboard(findViewById(R.id.hwj));
        super.cancel();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        KeyboardUtils.dismissKeyboard(findViewById(R.id.hwj));
        super.dismiss();
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_bridge_PhoneNumInputDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        Task.delay(100L).continueWith(new AContinuationS668S0100000_19(this, 30), Task.UI_THREAD_EXECUTOR);
    }

    private final void initListener() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.b98), new ACListenerS50S0100000_13(this, 38));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.b96), new ACListenerS50S0100000_13(this, 39));
    }

    private final void initView() {
        TextView textView = (TextView) findViewById(R.id._2qm_res_0x7f0abaaa);
        C811770Vm8 c811770Vm8 = this.builder;
        C811770Vm8 c811770Vm82 = null;
        if (c811770Vm8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("builder");
            c811770Vm8 = null;
        }
        textView.setText(c811770Vm8.LIZ);
        TextView textView2 = (TextView) findViewById(R.id._1is_res_0x7f0ab320);
        C811770Vm8 c811770Vm83 = this.builder;
        if (c811770Vm83 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("builder");
            c811770Vm83 = null;
        }
        textView2.setText(c811770Vm83.LIZIZ);
        TextView textView3 = (TextView) findViewById(R.id.hwj);
        C811770Vm8 c811770Vm84 = this.builder;
        if (c811770Vm84 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("builder");
            c811770Vm84 = null;
        }
        c811770Vm84.getClass();
        textView3.setHint((CharSequence) null);
        TextView textView4 = (TextView) findViewById(R.id.b98);
        C811770Vm8 c811770Vm85 = this.builder;
        if (c811770Vm85 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("builder");
            c811770Vm85 = null;
        }
        textView4.setText(c811770Vm85.LIZJ);
        TextView textView5 = (TextView) findViewById(R.id.b96);
        C811770Vm8 c811770Vm86 = this.builder;
        if (c811770Vm86 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("builder");
        } else {
            c811770Vm82 = c811770Vm86;
        }
        textView5.setText(c811770Vm82.LIZLLL);
        ((TextView) findViewById(R.id.b98)).setEnabled(false);
        findViewById(R.id.b98).setAlpha(0.34f);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_bridge_PhoneNumInputDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AppCompatDialog appCompatDialog) {
        super.show();
        DialogLancet.injectIfEnable(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_bridge_PhoneNumInputDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_bridge_PhoneNumInputDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(appCompatDialog);
        C1254790ieI.LIZ(appCompatDialog);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PhoneNumInputDialog(Context context) {
        this(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_bridge_PhoneNumInputDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AppCompatDialog appCompatDialog) {
        Intrinsics.checkNotNull(appCompatDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(appCompatDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(appCompatDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_bridge_PhoneNumInputDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_bridge_PhoneNumInputDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AppCompatDialog appCompatDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_bridge_PhoneNumInputDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        } else {
            ModalEventMonitor.record(3, appCompatDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_bridge_PhoneNumInputDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        }
    }

    public final boolean isValidPhoneNumber(String str) {
        if (str == null || str.length() != 11 || !StringsKt__StringsJVMKt.startsWith$default(str, ProfileManager.VERSION, false, 2, null)) {
            return false;
        }
        return true;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_bridge_PhoneNumInputDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AppCompatDialog appCompatDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_bridge_PhoneNumInputDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(appCompatDialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_bridge_PhoneNumInputDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_bridge_PhoneNumInputDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(appCompatDialog);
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

    public final void afterTextChanged(Editable editable) {
        if (StringsKt__StringsKt.trim((CharSequence) editable.toString()).toString().length() == 11) {
            ((TextView) findViewById(R.id.b98)).setEnabled(true);
            findViewById(R.id.b98).setAlpha(1.0f);
        } else {
            ((TextView) findViewById(R.id.b98)).setEnabled(false);
            findViewById(R.id.b98).setAlpha(0.34f);
        }
        findViewById(R.id._1jd_res_0x7f0ab339).setVisibility(8);
        if (!this.hasInput) {
            this.hasInput = true;
            C811770Vm8 c811770Vm8 = this.builder;
            if (c811770Vm8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("builder");
                c811770Vm8 = null;
            }
            sendMobEvent("gc_order_selfinfo_action", c811770Vm8.LJI, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("action", "input_phone")));
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        Window window = getWindow();
        Intrinsics.checkNotNull(window);
        window.setLayout(-1, -2);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d319f, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.rootView = viewInflate;
        setContentView(viewInflate);
        initView();
        initListener();
        ((TextView) findViewById(R.id.hwj)).addTextChangedListener(new SimpleTextWatcher() { // from class: X.0VmD
            @Override // com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher, android.text.TextWatcher
            public final void afterTextChanged(Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
                this.a.afterTextChanged(s);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneNumInputDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void sendMobEvent(final String str, final JSONObject jSONObject, final Map<String, String> map) {
        Task.call(new Callable() { // from class: X.01aU
            @Override // java.util.concurrent.Callable
            public final Object call() {
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 != null) {
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, jSONObject.optString(next, ""));
                    }
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str, map, "com.ss.android.ugc.aweme.bridge.PhoneNumInputDialog", "com.ss.android.ugc.aweme.bridge.PhoneNumInputDialog$sendMobEvent$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        }, MobClickHelper.getExecutorService());
    }
}
