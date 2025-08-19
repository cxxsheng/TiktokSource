package com.ss.android.ugc.aweme.favorites.folder.ui;

import X.C1090930eO0;
import X.C10H8;
import X.C1121320fB1;
import X.C1254790ieI;
import X.C12ZW;
import X.C1865307Ce;
import X.C19252910Ds;
import X.C19261510Ha;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C382470EsM;
import X.C841460Wsv;
import X.InterfaceC1341310ktq;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS112S0100000_25;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.Editable;
import android.text.Selection;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.util.KeyboardUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ProfileCollectLargeFontModeExp;
import com.ss.android.ugc.aweme.favorites.exp.FavoritesOptBySocialExp;
import com.ss.android.ugc.aweme.favorites.folder.FavoritesExternalKt;
import com.ss.android.ugc.aweme.favorites.folder.misc.FavoritesApiWrapper;
import com.ss.android.ugc.aweme.favorites.folder.misc.FavoritesMaintainAction;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.platform.collect.api.ICollectService;
import com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager;
import com.ss.android.ugc.aweme.platform.collect.imp.aweme.AwemeCollectEventManager;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.util.ProfileDynamicTextHelper;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public class MaintainFavoritesFolderDialog extends BottomSheetDialog {
    public static final C841460Wsv Companion = new C841460Wsv();
    public static final String HINT_FAVORITES_NAME_DEFAULT = "输入收藏夹名称";
    public Function2<? super Dialog, ? super Integer, Unit> callback;
    public final Lazy coverCircleOptions$delegate;
    public Disposable coverDisposable;
    public String croppedCoverUri;
    public EditText etName;
    public Disposable excessTextLimitToastDisposable;
    public final Lazy excessTextLimitToastThrottleTask$delegate;
    public SmartImageView ivCover;
    public DmtTextView mPermissionDescDetail;
    public FavoritesMaintainAction maintainAction;
    public Disposable maintainDisposable;
    public final Lazy mobPanelType$delegate;
    public DmtSettingSwitch permissionBtn;
    public Function0<Unit> removeListener;
    public final Lazy textWatcher$delegate;
    public TextView tvCancel;
    public TextView tvEnter;

    private final String mobCancelPos(boolean z) {
        return z ? "click_blank" : "click_button";
    }

    public Function2<Dialog, Integer, Unit> getCallback() {
        return this.callback;
    }

    public final EditText getEtName() {
        return this.etName;
    }

    public final SmartImageView getIvCover() {
        return this.ivCover;
    }

    public final FavoritesMaintainAction getMaintainAction() {
        return this.maintainAction;
    }

    public final Disposable getMaintainDisposable() {
        return this.maintainDisposable;
    }

    public final DmtSettingSwitch getPermissionBtn() {
        return this.permissionBtn;
    }

    public final TextView getTvCancel() {
        return this.tvCancel;
    }

    public final TextView getTvEnter() {
        return this.tvEnter;
    }

    private final CircleOptions getCoverCircleOptions() {
        return (CircleOptions) this.coverCircleOptions$delegate.getValue();
    }

    private final PublishSubject<Object> getExcessTextLimitToastThrottleTask() {
        return (PublishSubject) this.excessTextLimitToastThrottleTask$delegate.getValue();
    }

    private final String getMobPanelType() {
        return (String) this.mobPanelType$delegate.getValue();
    }

    private final C19261510Ha getTextWatcher() {
        return (C19261510Ha) this.textWatcher$delegate.getValue();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_MaintainFavoritesFolderDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        fixWindowWidthIssue();
        showKeyboard();
    }

    private final void configBottomSheetBehavior() {
        final View viewFindViewById = findViewById(R.id.ehu);
        if (viewFindViewById != null) {
            final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.04mA
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View v, float f) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View v, int i) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    if (i == 5) {
                        this.LIZ.getCallback().invoke(this.LIZ, 0);
                        this.LIZ.mobCancelDialog(true);
                    }
                }
            });
            TimonTransmit.android_view_View_post(viewFindViewById, new Runnable() { // from class: X.0Llx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    bottomSheetBehaviorFrom.setPeekHeight(viewFindViewById.getHeight());
                }
            });
        }
    }

    private final void fixWindowWidthIssue() {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            window.setAttributes(attributes);
        }
    }

    private final Activity getActivity() {
        Activity activity;
        Context context = getContext();
        if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
            return AppMonitor.INSTANCE.getCurrentActivity();
        }
        return activity;
    }

    private final boolean hideKeyboard() {
        EditText editText = this.etName;
        if (editText != null) {
            editText.clearFocus();
        }
        KeyboardUtil.INSTANCE.hideSoftInput(this.etName);
        EditText editText2 = this.etName;
        if (editText2 == null || !editText2.isFocused()) {
            return false;
        }
        return true;
    }

    private final void showKeyboard() {
        final EditText editText = this.etName;
        if (editText == null) {
            return;
        }
        editText.setFocusable(true);
        editText.setFocusableInTouchMode(true);
        editText.requestFocus();
        TimonTransmit.android_view_View_postDelayed(editText, new Runnable() { // from class: com.ss.android.ugc.aweme.favorites.folder.ui.MaintainFavoritesFolderDialog.showKeyboard.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final InputMethodManager inputMethodManager;
                Object systemService = this.getContext().getSystemService("input_method");
                if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
                    EditText editText2 = editText;
                    TransmitHandler transmitHandler = new TransmitHandler();
                    QmiHandler.setName2(transmitHandler, "MaintainFavoritesFolderDialog$showKeyboard$1_run");
                    inputMethodManager.showSoftInput(editText2, 2, new ResultReceiver(transmitHandler) { // from class: com.ss.android.ugc.aweme.favorites.folder.ui.MaintainFavoritesFolderDialog.showKeyboard.1.1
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
        }, 300L);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        hideKeyboard();
        EditText editText = this.etName;
        if (editText != null) {
            TimonTransmit.android_view_View_post(editText, new Runnable() { // from class: X.10Hc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    super/*com.google.android.material.bottomsheet.BottomSheetDialog*/.dismiss();
                }
            });
        }
        Disposable disposable = this.excessTextLimitToastDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.coverDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        KeyboardUtil keyboardUtil = KeyboardUtil.INSTANCE;
        Activity activity = getActivity();
        keyboardUtil.getClass();
        if (activity != null && KeyboardUtil.LIZ(activity.getWindow()) > 0) {
            super.onBackPressed();
        } else {
            getCallback().invoke(this, 0);
            mobCancelDialog(true);
        }
    }

    public final void checkTextLength() {
        Editable text;
        EditText editText = this.etName;
        if (editText == null || (text = editText.getText()) == null) {
            return;
        }
        Companion.getClass();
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
                    C841460Wsv c841460Wsv = Companion;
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

    public void maintainFavoritesFolder() {
        final String string;
        final Long id;
        final Boolean boolValueOf;
        List<? extends Aweme> list;
        DmtSettingSwitch dmtSettingSwitch;
        boolean z;
        FavoritesFolderInfo favoritesFolderInfo;
        Editable text;
        EditText editText = this.etName;
        if (editText != null && (text = editText.getText()) != null) {
            string = text.toString();
        } else {
            string = null;
        }
        if (this.maintainAction != FavoritesMaintainAction.CREATE && (favoritesFolderInfo = C19252910Ds.LIZ().LJFF) != null) {
            id = favoritesFolderInfo.getId();
        } else {
            id = null;
        }
        if (FavoritesOptBySocialExp.LIZ() && (dmtSettingSwitch = this.permissionBtn) != null && dmtSettingSwitch.getVisibility() == 0) {
            DmtSettingSwitch dmtSettingSwitch2 = this.permissionBtn;
            if (dmtSettingSwitch2 != null && !dmtSettingSwitch2.isChecked()) {
                z = true;
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        } else {
            boolValueOf = null;
        }
        final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.favorites.folder.ui.MaintainFavoritesFolderDialog$maintainFavoritesFolder$realMaintain$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                MaintainFavoritesFolderDialog maintainFavoritesFolderDialog = this.this$0;
                maintainFavoritesFolderDialog.setMaintainDisposable(FavoritesApiWrapper.LJFF(maintainFavoritesFolderDialog.getMaintainAction(), string, this.this$0.croppedCoverUri, boolValueOf, id).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS922S0100000_38(this.this$0, 313), 43), new AConsumerS112S0100000_25((Function1) new ALambdaS904S0100000_20(this.this$0, 119), 43)));
                return Unit.INSTANCE;
            }
        };
        if (!Intrinsics.areEqual(C19252910Ds.LIZ().LJIJI, "batch_management") && (list = C19252910Ds.LIZ().LJ) != null && !list.isEmpty() && C19252910Ds.LIZ().LJ.get(0).getCollectStatus() == 0) {
            Aweme aweme = C19252910Ds.LIZ().LJ.get(0);
            ICollectService.LIZ.getClass();
            AwemeCollectEventManager awemeCollectEventManagerLIZ = C1121320fB1.LIZ().LIZ();
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            this.removeListener = awemeCollectEventManagerLIZ.LIZ(aid, new InterfaceC1341310ktq() { // from class: X.0kuP
                @Override // X.InterfaceC1341310ktq
                public final void LIZ(InterfaceC1340790kt0 interfaceC1340790kt0, ICollectEventManager.CollectEventReason reason, String str) {
                    Intrinsics.checkNotNullParameter(interfaceC1340790kt0, "<unused var>");
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    Intrinsics.checkNotNullParameter(str, "<unused var>");
                    if (reason == ICollectEventManager.CollectEventReason.COLLECT_SUCCESS) {
                        function0.invoke();
                        Function0<Unit> function02 = this.removeListener;
                        if (function02 != null) {
                            function02.invoke();
                        }
                    }
                }
            }, null);
            getCallback().invoke(null, 4);
        } else {
            function0.invoke();
        }
        getCallback().invoke(this, 1);
    }

    public final void initView() {
        TextView textView;
        FavoritesMaintainAction favoritesMaintainAction = this.maintainAction;
        FavoritesMaintainAction favoritesMaintainAction2 = FavoritesMaintainAction.CREATE;
        if (favoritesMaintainAction != favoritesMaintainAction2) {
            return;
        }
        View viewFindViewById = findViewById(R.id.s_9_res_0x7f0a7eb4);
        if (!(viewFindViewById instanceof View)) {
            viewFindViewById = null;
        }
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        DmtSettingSwitch dmtSettingSwitch = (DmtSettingSwitch) findViewById(R.id.s_x_res_0x7f0a7ea8);
        this.permissionBtn = dmtSettingSwitch;
        if (dmtSettingSwitch != null) {
            dmtSettingSwitch.setEnableTouch(false);
        }
        DmtSettingSwitch dmtSettingSwitch2 = this.permissionBtn;
        if (dmtSettingSwitch2 != null) {
            dmtSettingSwitch2.setChecked(true);
        }
        this.mPermissionDescDetail = (DmtTextView) findViewById(R.id.s_0_res_0x7f0a7eab);
        View viewFindViewById2 = findViewById(R.id.s_0_res_0x7f0a7eab);
        if ((viewFindViewById2 instanceof View) && viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(0);
        }
        View viewFindViewById3 = findViewById(R.id.s_y_res_0x7f0a7ea9);
        if ((viewFindViewById3 instanceof View) && viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new DebounceOnClickListener() { // from class: X.10Gc
                {
                    super(800L);
                }

                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    DmtSettingSwitch permissionBtn = this.a.getPermissionBtn();
                    if (permissionBtn != null) {
                        permissionBtn.setChecked(!permissionBtn.isChecked());
                    }
                }
            });
        }
        DmtSettingSwitch dmtSettingSwitch3 = this.permissionBtn;
        if (dmtSettingSwitch3 != null) {
            dmtSettingSwitch3.setChecked(false);
        }
        DmtTextView dmtTextView = this.mPermissionDescDetail;
        if (dmtTextView != null) {
            dmtTextView.setText(ProfileDynamicTextHelper.LIZ(ProfileDynamicTextHelper.ProfileDynamicText.CREATE_FAVORITES_PUBLIC));
        }
        if (FavoritesOptBySocialExp.LIZ() && this.maintainAction == favoritesMaintainAction2 && (textView = this.tvEnter) != null) {
            textView.setText("确认");
        }
        if (ProfileCollectLargeFontModeExp.LIZ()) {
            TextView textView2 = this.tvCancel;
            if (textView2 != null) {
                ProfileLargeFontModeUtil.LIZ.getClass();
                textView2.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
            }
            TextView textView3 = this.tvEnter;
            if (textView3 != null) {
                ProfileLargeFontModeUtil.LIZ.getClass();
                textView3.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
            }
            TextView textView4 = (TextView) findViewById(R.id.tv_title);
            if (textView4 != null) {
                ProfileLargeFontModeUtil.LIZ.getClass();
                textView4.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(17));
            }
            TextView textView5 = (TextView) findViewById(R.id.hw__res_0x7f0a36ee);
            if (textView5 != null) {
                ProfileLargeFontModeUtil.LIZ.getClass();
                textView5.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
            }
            AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById(R.id.s_z_res_0x7f0a7eaa);
            if (appCompatTextView != null) {
                ProfileLargeFontModeUtil.LIZ.getClass();
                appCompatTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
            }
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) findViewById(R.id.s_0_res_0x7f0a7eab);
            if (appCompatTextView2 != null) {
                ProfileLargeFontModeUtil.LIZ.getClass();
                appCompatTextView2.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(13));
            }
        }
    }

    public final void setEtName(EditText editText) {
        this.etName = editText;
    }

    public final void setIvCover(SmartImageView smartImageView) {
        this.ivCover = smartImageView;
    }

    public final void setMaintainDisposable(Disposable disposable) {
        this.maintainDisposable = disposable;
    }

    public final void setPermissionBtn(DmtSettingSwitch dmtSettingSwitch) {
        this.permissionBtn = dmtSettingSwitch;
    }

    public final void setTvCancel(TextView textView) {
        this.tvCancel = textView;
    }

    public final void setTvEnter(TextView textView) {
        this.tvEnter = textView;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_MaintainFavoritesFolderDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_MaintainFavoritesFolderDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_MaintainFavoritesFolderDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    public void setCallback(Function2<? super Dialog, ? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.callback = function2;
    }

    public final void setMaintainAction(FavoritesMaintainAction favoritesMaintainAction) {
        Intrinsics.checkNotNullParameter(favoritesMaintainAction, "<set-?>");
        this.maintainAction = favoritesMaintainAction;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_MaintainFavoritesFolderDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_MaintainFavoritesFolderDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_MaintainFavoritesFolderDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_MaintainFavoritesFolderDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_MaintainFavoritesFolderDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_MaintainFavoritesFolderDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_MaintainFavoritesFolderDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_MaintainFavoritesFolderDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_MaintainFavoritesFolderDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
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

    public final void mobCancelDialog(boolean z) {
        String aid;
        String authorUid;
        String str;
        if (C19252910Ds.LIZ().LJIILJJIL != FavoritesMaintainAction.MODIFY) {
            String cancelPos = mobCancelPos(z);
            String panelType = getMobPanelType();
            Intrinsics.checkNotNullParameter(cancelPos, "cancelPos");
            Intrinsics.checkNotNullParameter(panelType, "panelType");
            Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) C19252910Ds.LIZ().LJ);
            Pair[] pairArr = new Pair[5];
            pairArr[0] = TuplesKt.to("enter_from", C19252910Ds.LIZ().LIZIZ);
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            pairArr[1] = TuplesKt.to("group_id", aid);
            if (aweme != null) {
                authorUid = aweme.getAuthorUid();
            } else {
                authorUid = null;
            }
            pairArr[2] = TuplesKt.to("author_id", authorUid);
            pairArr[3] = TuplesKt.to("cancel_position", cancelPos);
            pairArr[4] = TuplesKt.to("cancel_type", panelType);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("add_favorite_panel_folder_cancel", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "onFavoritesPanelCancel", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
            String str2 = C19252910Ds.LIZ().LJIJI;
            if (z) {
                str = "click_blank";
            } else {
                str = "click_button";
            }
            C10H8.LJI(null, null, str2, str);
        }
    }

    /* JADX WARN: Type inference failed for: r0v49, types: [T, kotlin.Unit] */
    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        String strLIZIZ;
        Video video;
        UrlModel cover;
        List<String> urlList;
        String strSimpleCoverUrl;
        Window window;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d32a9);
        View viewFindViewById = findViewById(R.id.ehu);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(0);
        }
        if (!C19252910Ds.LIZ().LJIILIIL && (window = getWindow()) != null) {
            window.setDimAmount(0.0f);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setWindowAnimations(-1);
        }
        C1090930eO0.LIZ(getWindow(), -1);
        configBottomSheetBehavior();
        EditText editText = (EditText) findViewById(R.id.hw__res_0x7f0a36ee);
        String name = null;
        if (editText != null) {
            editText.setHint(HINT_FAVORITES_NAME_DEFAULT);
            editText.addTextChangedListener(getTextWatcher());
            editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.10He
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    if (keyEvent == null || keyEvent.getKeyCode() != 66) {
                        return false;
                    }
                    return true;
                }
            });
        } else {
            editText = null;
        }
        this.etName = editText;
        TextView textView = (TextView) findViewById(R.id._1lv_res_0x7f0ab39c);
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(textView, this, 476));
            textView.setEnabled(false);
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        } else {
            textView = null;
        }
        this.tvEnter = textView;
        TextView textView2 = (TextView) findViewById(R.id.tv_cancel);
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS16S0200000_2(textView2, this, 477));
        } else {
            textView2 = null;
        }
        this.tvCancel = textView2;
        SmartImageView smartImageView = (SmartImageView) findViewById(R.id.mzb);
        if (smartImageView != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            smartImageView.setPlaceholderImage(C12ZW.LIZJ(context, R.drawable.__res_0x7f084f6c));
            smartImageView.setCircleOptions(getCoverCircleOptions());
            FavoritesFolderInfo favoritesFolderInfo = C19252910Ds.LIZ().LJFF;
            if (favoritesFolderInfo != null && (strSimpleCoverUrl = favoritesFolderInfo.simpleCoverUrl()) != null) {
                smartImageView.display(new LightenImageRequestBuilder(strSimpleCoverUrl).LIZ());
            }
        } else {
            smartImageView = null;
        }
        this.ivCover = smartImageView;
        View viewFindViewById2 = findViewById(R.id.v9__res_0x7f0a9185);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 2015));
        }
        EditText editText2 = this.etName;
        if (editText2 != null) {
            editText2.setBackgroundColor(0);
        }
        FavoritesMaintainAction favoritesMaintainAction = C19252910Ds.LIZ().LJIILJJIL;
        FavoritesMaintainAction favoritesMaintainAction2 = FavoritesMaintainAction.MODIFY;
        if (favoritesMaintainAction == favoritesMaintainAction2 && C19252910Ds.LIZ().LJFF != null) {
            this.maintainAction = favoritesMaintainAction2;
            EditText editText3 = this.etName;
            if (editText3 != null) {
                FavoritesFolderInfo favoritesFolderInfo2 = C19252910Ds.LIZ().LJFF;
                if (favoritesFolderInfo2 != null) {
                    name = favoritesFolderInfo2.getName();
                }
                editText3.setText(name);
            }
            TextView textView3 = (TextView) findViewById(R.id.tv_title);
            if (textView3 != null) {
                textView3.setText(getContext().getString(R.string.__res_0x7f117c67));
            }
        } else {
            this.maintainAction = FavoritesMaintainAction.CREATE;
            TextView textView4 = (TextView) findViewById(R.id.tv_title);
            if (textView4 != null) {
                textView4.setText(getContext().getString(R.string.__res_0x7f117bd1));
            }
            TextView textView5 = (TextView) findViewById(R.id.tv_title);
            if (textView5 != null) {
                textView5.setTypeface(Typeface.defaultFromStyle(1));
            }
            Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) C19252910Ds.LIZ().LJ);
            if (aweme != null && (video = aweme.getVideo()) != null && (cover = video.getCover()) != null && (urlList = cover.getUrlList()) != null) {
                strLIZIZ = C382470EsM.LIZIZ(urlList);
            } else {
                strLIZIZ = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) strLIZIZ);
            lightenImageRequestBuilderLoad.into(this.ivCover);
            lightenImageRequestBuilderLoad.display();
            this.croppedCoverUri = null;
            TextView textView6 = (TextView) findViewById(R.id.tv_title);
            if (textView6 != null) {
                textView6.setTypeface(Typeface.defaultFromStyle(1));
            }
        }
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaintainFavoritesFolderDialog(Context context, Function2<? super Dialog, ? super Integer, Unit> callback) {
        String uri;
        Video video;
        UrlModel cover;
        super(context, R.style.__res_0x7f120abd);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
        this.mobPanelType$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(260));
        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) C19252910Ds.LIZ().LJ);
        if (aweme != null && (video = aweme.getVideo()) != null && (cover = video.getCover()) != null) {
            uri = cover.getUri();
        } else {
            uri = null;
        }
        this.croppedCoverUri = uri;
        this.maintainAction = FavoritesMaintainAction.CREATE;
        this.coverCircleOptions$delegate = FavoritesExternalKt.LIZLLL(new ALambdaS833S0100000_2(context, 224));
        this.textWatcher$delegate = FavoritesExternalKt.LIZLLL(new ALambdaS869S0100000_38(this, 206));
        this.excessTextLimitToastThrottleTask$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS550S0200000_25(this, context, 29));
    }
}
