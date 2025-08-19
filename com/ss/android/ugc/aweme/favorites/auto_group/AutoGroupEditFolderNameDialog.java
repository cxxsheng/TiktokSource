package com.ss.android.ugc.aweme.favorites.auto_group;

import X.C10HK;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C841460Wsv;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.util.KeyboardUtil;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.favorites.folder.ui.MaintainFavoritesFolderDialog;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class AutoGroupEditFolderNameDialog extends BottomSheetDialog {
    public Disposable excessTextLimitToastDisposable;
    public final Lazy excessTextLimitToastThrottleTask$delegate;
    public final C10HK viewModel;

    public final C10HK getViewModel() {
        return this.viewModel;
    }

    private final PublishSubject<Object> getExcessTextLimitToastThrottleTask() {
        return (PublishSubject) this.excessTextLimitToastThrottleTask$delegate.getValue();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_auto_group_AutoGroupEditFolderNameDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        fixWindowWidthIssue();
        showKeyboard();
    }

    private final void fixWindowWidthIssue() {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            window.setAttributes(attributes);
        }
    }

    private final void showKeyboard() {
        final EditText editText = (EditText) findViewById(R.id.hw__res_0x7f0a36ee);
        if (editText == null) {
            return;
        }
        editText.setFocusable(true);
        editText.setFocusableInTouchMode(true);
        editText.requestFocus();
        TimonTransmit.android_view_View_post(editText, new Runnable() { // from class: com.ss.android.ugc.aweme.favorites.auto_group.AutoGroupEditFolderNameDialog.showKeyboard.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final InputMethodManager inputMethodManager;
                Object systemService = AutoGroupEditFolderNameDialog.this.getContext().getSystemService("input_method");
                if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
                    EditText editText2 = editText;
                    TransmitHandler transmitHandler = new TransmitHandler();
                    QmiHandler.setName2(transmitHandler, "AutoGroupEditFolderNameDialog$showKeyboard$1_run");
                    inputMethodManager.showSoftInput(editText2, 2, new ResultReceiver(transmitHandler) { // from class: com.ss.android.ugc.aweme.favorites.auto_group.AutoGroupEditFolderNameDialog.showKeyboard.1.1
                        @Override // android.os.ResultReceiver
                        public final void onReceiveResult(int i, Bundle bundle) {
                            if (i != 1 && i != 3) {
                                return;
                            }
                            inputMethodManager.toggleSoftInput(0, 0);
                        }
                    });
                    inputMethodManager.toggleSoftInput(2, 1);
                }
            }
        });
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        hideKeyboard();
        View viewFindViewById = findViewById(R.id.hw__res_0x7f0a36ee);
        if (viewFindViewById != null) {
            TimonTransmit.android_view_View_post(viewFindViewById, new Runnable() { // from class: X.0Wst
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    super/*com.google.android.material.bottomsheet.BottomSheetDialog*/.dismiss();
                }
            });
        }
    }

    private final boolean hideKeyboard() {
        View viewFindViewById = findViewById(R.id.hw__res_0x7f0a36ee);
        if (viewFindViewById != null) {
            viewFindViewById.clearFocus();
        }
        KeyboardUtil.INSTANCE.hideSoftInput(findViewById(R.id.hw__res_0x7f0a36ee));
        View viewFindViewById2 = findViewById(R.id.hw__res_0x7f0a36ee);
        if (viewFindViewById2 == null || !viewFindViewById2.isFocused()) {
            return false;
        }
        return true;
    }

    private final void initView() {
        Aweme aweme;
        List list = (List) this.viewModel.f.getValue();
        if (list != null && list.size() > 0) {
            ImageView imageView = (ImageView) findViewById(R.id.mzb);
            List list2 = (List) this.viewModel.f.getValue();
            if (list2 != null) {
                aweme = (Aweme) list2.get(0);
            } else {
                aweme = null;
            }
            loadAwemeCover(imageView, aweme);
        }
        TextView textView = (TextView) findViewById(R.id.hw__res_0x7f0a36ee);
        String value = this.viewModel.g.getValue();
        if (value == null) {
            value = "";
        }
        textView.setText(value);
        TextView textView2 = (TextView) findViewById(R.id.hw__res_0x7f0a36ee);
        textView2.addTextChangedListener(new TextWatcher() { // from class: X.0Wss
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                TextView textView3 = (TextView) this.a.findViewById(R.id._1lv_res_0x7f0ab39c);
                if (textView3 != null) {
                    boolean z = false;
                    if (editable != null && editable.length() != 0 && !StringsKt__StringsKt.isBlank(editable)) {
                        z = true;
                    }
                    textView3.setEnabled(z);
                }
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                this.a.checkTextLength();
            }
        });
        textView2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0Wsu
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i, KeyEvent keyEvent) {
                if (keyEvent == null || keyEvent.getKeyCode() != 66) {
                    return false;
                }
                return true;
            }
        });
        MaintainFavoritesFolderDialog.Companion.getClass();
        textView2.setHint(MaintainFavoritesFolderDialog.HINT_FAVORITES_NAME_DEFAULT);
        textView2.setBackgroundColor(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.tv_cancel), new ACListenerS40S0100000_2(this, 2008));
        View viewFindViewById = findViewById(R.id._1lv_res_0x7f0ab39c);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 2009));
        }
    }

    public final void checkTextLength() {
        Editable text;
        EditText editText = (EditText) findViewById(R.id.hw__res_0x7f0a36ee);
        if (editText == null || (text = editText.getText()) == null) {
            return;
        }
        MaintainFavoritesFolderDialog.Companion.getClass();
        int iLIZ = C841460Wsv.LIZ(text);
        if (iLIZ > 30) {
            if (iLIZ == 31) {
                String hexString = Integer.toHexString(text.charAt(text.length() - 1));
                if (StringsKt__StringsJVMKt.equals(hexString, "FE0F", true) || StringsKt__StringsJVMKt.equals(hexString, "FE0E", true)) {
                    return;
                }
            }
            getExcessTextLimitToastThrottleTask().onNext(0);
            int selectionEnd = Selection.getSelectionEnd(text);
            int length = text.length() - 1;
            if (length >= 0) {
                int iLIZIZ = 0;
                while (true) {
                    int i = length - 1;
                    C841460Wsv c841460Wsv = MaintainFavoritesFolderDialog.Companion;
                    Character chValueOf = Character.valueOf(text.charAt(length));
                    c841460Wsv.getClass();
                    iLIZIZ += C841460Wsv.LIZIZ(chValueOf);
                    if (iLIZ - iLIZIZ > 30) {
                        if (i < 0) {
                            break;
                        } else {
                            length = i;
                        }
                    } else {
                        break;
                    }
                }
                length = 0;
            } else {
                length = 0;
            }
            editText.setText(FeedDescExternalKt.substringSafely(text, 0, length));
            Editable text2 = editText.getText();
            if (text2 == null) {
                return;
            }
            int length2 = text2.length();
            if (selectionEnd > length2) {
                selectionEnd = length2;
            }
            Selection.setSelection(text2, selectionEnd);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_auto_group_AutoGroupEditFolderNameDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_auto_group_AutoGroupEditFolderNameDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_auto_group_AutoGroupEditFolderNameDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d329e);
        initView();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_auto_group_AutoGroupEditFolderNameDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_auto_group_AutoGroupEditFolderNameDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_auto_group_AutoGroupEditFolderNameDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_auto_group_AutoGroupEditFolderNameDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_auto_group_AutoGroupEditFolderNameDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_auto_group_AutoGroupEditFolderNameDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_auto_group_AutoGroupEditFolderNameDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
        if (bottomSheetDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((bottomSheetDialog instanceof BottomSheetDialog) || (bottomSheetDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (bottomSheetDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(bottomSheetDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_auto_group_AutoGroupEditFolderNameDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_auto_group_AutoGroupEditFolderNameDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(bottomSheetDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                c2252541CzJ.LJIIIIZZ(bottomSheetDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(bottomSheetDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(bottomSheetDialog));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoGroupEditFolderNameDialog(Context context, C10HK viewModel) {
        super(context, R.style.__res_0x7f120abd);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
        this.excessTextLimitToastThrottleTask$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS545S0200000_20(this, context, 40));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void loadAwemeCover(android.widget.ImageView r5, com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            r4 = this;
            com.bytedance.lighten.core.CircleOptions$Builder r3 = com.bytedance.lighten.core.CircleOptions.newBuilder()
            r0 = 4
            float r2 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r1 = r0.getDisplayMetrics()
            r0 = 1
            float r0 = android.util.TypedValue.applyDimension(r0, r2, r1)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            float r0 = (float) r0
            r3.cornersRadius(r0)
            com.bytedance.lighten.core.CircleOptions r2 = r3.build()
            r1 = 0
            if (r6 == 0) goto L38
            com.ss.android.ugc.aweme.feed.model.Video r0 = r6.getVideo()
            if (r0 == 0) goto L52
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getResetCover()
            if (r0 == 0) goto L50
            com.ss.android.ugc.aweme.feed.model.Video r0 = r6.getVideo()
            if (r0 == 0) goto L38
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = r0.getResetCover()
        L38:
            X.08hE r0 = X.C2227308hI.LIZ(r1)
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r0)
            r1.circle(r2)
            r0 = 2131253117(0x7f08577d, float:1.8122927E38)
            r1.placeholder(r0)
            r1.intoImageView(r5)
            r1.display()
            return
        L50:
            if (r6 == 0) goto L38
        L52:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r6.getVideo()
            if (r0 == 0) goto L38
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = r0.getCover()
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.favorites.auto_group.AutoGroupEditFolderNameDialog.loadAwemeCover(android.widget.ImageView, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
