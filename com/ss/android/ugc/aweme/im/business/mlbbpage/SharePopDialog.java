package com.ss.android.ugc.aweme.im.business.mlbbpage;

import X.C1254790ieI;
import X.C1718820uij;
import X.C1744080vNT;
import X.C1745020vOz;
import X.C1754270vdu;
import X.C1865307Ce;
import X.C1866710yZG;
import X.C2021107p8;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C555440Ljf;
import X.InterfaceC1731420v33;
import Y.ACListenerS72S0100000_35;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IBinder;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.im.business.mlbbpage.SharePopDialog;
import com.ss.android.ugc.aweme.im.internal.ILegacyService;
import com.ss.android.ugc.aweme.im.sdk.chat.ToastLengthFilter;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.share.model.IMGameSharePackage;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes38.dex */
public final class SharePopDialog extends AppCompatDialog {
    public final Activity activity;
    public AvatarImageView avatar;
    public final InterfaceC1731420v33<Boolean> callback;
    public View cancelBtn;
    public RemoteImageView coverImg;
    public EditText leaveMsg;
    public View sendBtn;
    public final SharePackage sharePackage;
    public final IMUser user;
    public TextView userName;

    public final Activity getActivity() {
        return this.activity;
    }

    public final InterfaceC1731420v33<Boolean> getCallback() {
        return this.callback;
    }

    public final SharePackage getSharePackage() {
        return this.sharePackage;
    }

    public final IMUser getUser() {
        return this.user;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        hideKeyboard();
        EventBusWrapper.post(new C1718820uij(0));
        EventBusWrapper.unregister(this);
    }

    public final void hideKeyboard() {
        InputMethodManager inputMethodManager;
        Object systemService = getContext().getSystemService("input_method");
        IBinder windowToken = null;
        if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
            EditText editText = this.leaveMsg;
            if (editText != null) {
                windowToken = editText.getWindowToken();
            }
            inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        String uid;
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_mlbbpage_SharePopDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        EventBusWrapper.register(this);
        IMUser iMUser = this.user;
        if (iMUser != null) {
            uid = iMUser.getUid();
        } else {
            uid = null;
        }
        logGameInvitePopup(String.valueOf(uid), "show", "");
    }

    public final void showKeyBoard() {
        InputMethodManager inputMethodManager;
        Object systemService = getContext().getSystemService("input_method");
        if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
            inputMethodManager.showSoftInput(this.leaveMsg, 1);
        }
    }

    private final void initListener() {
        setCanceledOnTouchOutside(false);
        EditText editText = this.leaveMsg;
        if (editText != null) {
            editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.15OU
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    if (z) {
                        EventBusWrapper.post(new C1718820uij(4));
                        this.a.showKeyBoard();
                    } else {
                        this.a.hideKeyboard();
                    }
                }
            });
        }
        EditText editText2 = this.leaveMsg;
        if (editText2 != null) {
            editText2.setFilters(new InputFilter[]{new ToastLengthFilter(Constants.LIZIZ)});
        }
        View view = this.cancelBtn;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS72S0100000_35(this, 33));
        }
        View view2 = this.sendBtn;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS72S0100000_35(this, 34));
        }
        setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0x1n
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                EditText editText3;
                String uid;
                if (i != 4 || ((editText3 = this.a.leaveMsg) != null && editText3.isFocused())) {
                    return false;
                }
                SharePopDialog sharePopDialog = this.a;
                IMUser user = sharePopDialog.getUser();
                if (user != null) {
                    uid = user.getUid();
                } else {
                    uid = null;
                }
                sharePopDialog.logGameInvitePopup(String.valueOf(uid), "cancel", "");
                InterfaceC1845690y1M openPlatform = PlatformAbility.LIZIZ.getOpenPlatform();
                String simpleName = this.a.getActivity().getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                openPlatform.LJFF(simpleName);
                this.a.dismiss();
                return false;
            }
        });
    }

    public final void sendMsg() {
        int length;
        String string;
        Editable text;
        Editable text2;
        if (this.sharePackage == null) {
            return;
        }
        EditText editText = this.leaveMsg;
        if (editText != null && (text2 = editText.getText()) != null) {
            length = text2.length();
        } else {
            length = 0;
        }
        if (length > Constants.LIZIZ) {
            C1745020vOz.LIZIZ(getContext(), R.string.__res_0x7f11442a, 0, 12);
            return;
        }
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        TextView textView = this.userName;
        if (textView != null) {
            C1744080vNT.LJI(textView, this.sharePackage, LinkScene.OUT_SHARE);
        }
        ILegacyService iLegacyServiceLJFF = C1754270vdu.LJFF();
        IMUser iMUser = this.user;
        Intrinsics.checkNotNull(iMUser, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMContact");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt__CollectionsJVMKt.listOf(iMUser));
        EditText editText2 = this.leaveMsg;
        if (editText2 != null && (text = editText2.getText()) != null) {
            string = text.toString();
        } else {
            string = null;
        }
        iLegacyServiceLJFF.LJJJJJL(mutableList, string, this.sharePackage, null, string2, null, null);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_mlbbpage_SharePopDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AppCompatDialog appCompatDialog) {
        super.show();
        DialogLancet.injectIfEnable(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_mlbbpage_SharePopDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_mlbbpage_SharePopDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(appCompatDialog);
        C1254790ieI.LIZ(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_mlbbpage_SharePopDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AppCompatDialog appCompatDialog) {
        Intrinsics.checkNotNull(appCompatDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(appCompatDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(appCompatDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_mlbbpage_SharePopDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_mlbbpage_SharePopDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AppCompatDialog appCompatDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_mlbbpage_SharePopDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        } else {
            ModalEventMonitor.record(3, appCompatDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_mlbbpage_SharePopDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        }
    }

    @Subscribe
    public final void onEvent(C2021107p8 event) {
        EditText editText;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.LIZ && (editText = this.leaveMsg) != null) {
            editText.clearFocus();
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_mlbbpage_SharePopDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AppCompatDialog appCompatDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_mlbbpage_SharePopDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(appCompatDialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_mlbbpage_SharePopDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_mlbbpage_SharePopDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(appCompatDialog);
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

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.__res_0x7f0d17aa);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        Window window2 = getWindow();
        if (window2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window2, 1024, 1024);
        }
        this.leaveMsg = (EditText) findViewById(R.id.omx);
        this.cancelBtn = findViewById(R.id.x5j);
        this.sendBtn = findViewById(R.id.x5m);
        this.avatar = (AvatarImageView) findViewById(R.id.bed);
        this.userName = (TextView) findViewById(R.id.user_name);
        this.coverImg = (RemoteImageView) findViewById(R.id.x5l);
        bind(this.user);
        initListener();
    }

    private final void bind(IMContact iMContact) {
        String url;
        if (iMContact != null && (iMContact instanceof IMUser)) {
            TextView textView = this.userName;
            if (textView != null) {
                textView.setText(iMContact.getDisplayName());
            }
            TextView textView2 = this.userName;
            if (textView2 != null) {
                C1744080vNT.LIZLLL(textView2, ((IMUser) iMContact).getUid());
            }
            AvatarImageView avatarImageView = this.avatar;
            if (avatarImageView != null) {
                C555440Ljf c555440Ljf = new C555440Ljf(avatarImageView);
                c555440Ljf.LIZ.setUrlModel(((IMUser) iMContact).getAvatarThumb());
                c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
                c555440Ljf.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
                c555440Ljf.LIZ.LJJI = true;
                c555440Ljf.LIZ("cause_SharePopDialog");
                Drawable drawable = ContextCompat.getDrawable(this.activity, R.drawable.im_ic_img_signin_defaultavatar);
                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                frescoLoadParams.LJJIIZ = drawable;
                ImFrescoHelper.loadFresco(frescoLoadParams);
            }
            RemoteImageView remoteImageView = this.coverImg;
            if (remoteImageView != null) {
                SharePackage sharePackage = this.sharePackage;
                String url2 = null;
                if (sharePackage != null) {
                    url = sharePackage.getUrl();
                } else {
                    url = null;
                }
                if (!TextUtils.isEmpty(url)) {
                    C555440Ljf c555440Ljf2 = new C555440Ljf(this.coverImg);
                    SharePackage sharePackage2 = this.sharePackage;
                    if (sharePackage2 != null) {
                        url2 = sharePackage2.getUrl();
                    }
                    FrescoLoadParams frescoLoadParams2 = c555440Ljf2.LIZ;
                    frescoLoadParams2.LIZLLL = url2;
                    frescoLoadParams2.setConfig(Bitmap.Config.ARGB_8888);
                    c555440Ljf2.LIZ("cause_SharePopDialog2");
                    Drawable drawable2 = ContextCompat.getDrawable(this.activity, R.drawable.im_ic_game_invite);
                    FrescoLoadParams frescoLoadParams3 = c555440Ljf2.LIZ;
                    frescoLoadParams3.LJJIIZ = drawable2;
                    ImFrescoHelper.loadFresco(frescoLoadParams3);
                    return;
                }
                remoteImageView.setImageResource(R.drawable.im_msg_game_default);
            }
        }
    }

    public final void logGameInvitePopup(String str, String str2, String str3) {
        SharePackage sharePackage = this.sharePackage;
        if (!(sharePackage instanceof IMGameSharePackage)) {
            return;
        }
        Intrinsics.checkNotNullParameter(sharePackage, "<this>");
        if (sharePackage.getExtras().getInt("invite_share_from", -1) != 0) {
            return;
        }
        String str4 = "";
        if (str == null) {
            str = "";
        }
        SharePackage sharePackage2 = this.sharePackage;
        Intrinsics.checkNotNullParameter(sharePackage2, "<this>");
        String strValueOf = String.valueOf(sharePackage2.getExtras().getInt("game_id", -1));
        SharePackage sharePackage3 = this.sharePackage;
        Intrinsics.checkNotNullParameter(sharePackage3, "<this>");
        String string = sharePackage3.getExtras().getString("link_id");
        if (string != null) {
            str4 = string;
        }
        HashMap map = new HashMap();
        map.put("to_user_id", str);
        map.put("event_type", str2);
        map.put("is_with_text", str3);
        map.put("game_app_id", strValueOf);
        map.put("link_id", str4);
        map.put("params_for_special", "game_invite");
        C1866710yZG.LJFF("game_invite_popup", map);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharePopDialog(Activity activity, SharePackage sharePackage, IMUser iMUser, InterfaceC1731420v33<Boolean> interfaceC1731420v33) {
        super(activity, R.style.__res_0x7f1208ca);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.sharePackage = sharePackage;
        this.user = iMUser;
        this.callback = interfaceC1731420v33;
    }
}
