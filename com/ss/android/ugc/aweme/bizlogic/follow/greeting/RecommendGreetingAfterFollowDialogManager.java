package com.ss.android.ugc.aweme.bizlogic.follow.greeting;

import X.C05NZ;
import X.C19314610ab;
import X.C430101f6;
import X.C817760Vvn;
import X.InterfaceC857550Xdm;
import Y.ACListenerS259S0200000_38;
import android.content.Context;
import android.content.DialogInterface;
import android.text.BidiFormatter;
import android.text.Editable;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.LengthLimitTextWatcher;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class RecommendGreetingAfterFollowDialogManager {
    public static final RecommendGreetingAfterFollowDialogManager LIZ = new RecommendGreetingAfterFollowDialogManager();

    public static final String LIZIZ(int i, String str) {
        int length;
        BidiFormatter bidiFormatter = BidiFormatter.getInstance();
        if (str != null) {
            length = str.length();
        } else {
            length = 0;
        }
        if (length > i) {
            if (str != null) {
                str = str.substring(0, i);
                Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
            } else {
                str = null;
            }
        }
        String strUnicodeWrap = bidiFormatter.unicodeWrap(str);
        if (strUnicodeWrap == null) {
            return "";
        }
        return strUnicodeWrap;
    }

    public static void LIZ(Context context, final User user, final C19314610ab config) {
        String nickname;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        if (user == null) {
            return;
        }
        final C05NZ c05nz = new C05NZ(context);
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.title(C817760Vvn.LJFF(R.string.__res_0x7f1175b7));
        duxAlertDialogBuilder.body(c05nz);
        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "取消", new ACListenerS259S0200000_38(c05nz, config, 0), (ButtonStyleController.TextColorType) null, 4, (Object) null);
        DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "发送", new ACListenerS259S0200000_38(c05nz, config, 1), (ButtonStyleController.TextColorType) null, 4, (Object) null);
        duxAlertDialogBuilder.LJIILL(new InterfaceC857550Xdm() { // from class: X.08dt
            @Override // X.InterfaceC857550Xdm
            public final void loadTopImg(final ImageView imageView) {
                UrlModel avatarMedium;
                Intrinsics.checkNotNullParameter(imageView, "imageView");
                C19314610ab c19314610ab = config;
                User user2 = user;
                TimonTransmit.android_view_View_post(imageView, new Runnable() { // from class: X.04H9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                        layoutParams.height = DuxUnitExtensionKt.dp2px(57);
                        layoutParams.width = DuxUnitExtensionKt.dp2px(57);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
                    }
                });
                if (!Intrinsics.areEqual(c19314610ab.LIZ, "others_homepage") && !Intrinsics.areEqual(c19314610ab.LIZ, "personal_homepage")) {
                    avatarMedium = user2.getAvatarThumb();
                } else {
                    avatarMedium = user2.getAvatarMedium();
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(avatarMedium));
                CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                builderNewBuilder.roundAsCircle(true);
                lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                lightenImageRequestBuilderLoad.intoImageView(imageView);
                lightenImageRequestBuilderLoad.display();
            }
        }, 0);
        duxAlertDialogBuilder.LIZIZ = new DialogInterface.OnShowListener() { // from class: X.10aZ
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "RecommendGreetingAfterFollowDialogManager$showDialog$dialog$4_onShow");
                final C05NZ c05nz2 = c05nz;
                transmitHandler.postDelayed(new Runnable() { // from class: X.10aa
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c05nz2.LIZ.requestFocus();
                        C1220130hkO.LJ(2, c05nz2.LIZ);
                    }
                }, 200L);
                Function0<Unit> function0 = config.LIZLLL;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        };
        duxAlertDialogBuilder.cancelable(true);
        DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
        duxAlertDialogBuild.setCanceledOnTouchOutside(false);
        AppCompatImageView appCompatImageView = c05nz.LIZLLL;
        if (appCompatImageView != null) {
            appCompatImageView.setVisibility(8);
        }
        ViewExtensionFunctionsKt.onDebounceClick(500L, appCompatImageView, new ALambdaS920S0100000_36(c05nz, 85));
        DuxTextView duxTextView = c05nz.LIZIZ;
        if (duxTextView != null) {
            duxTextView.setVisibility(8);
        }
        final EditText editText = c05nz.LIZ;
        if (editText != null) {
            editText.setVisibility(0);
        }
        final int iIntValue = ((Number) LeaveMsgAvatarMaxCharCountSetting.LIZ.getValue()).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("我是");
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null) {
            nickname = curUser.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        editText.setHint(LIZIZ(iIntValue, StringBuilderCache.release(sb)));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("最多输入 ");
        sb2.append(iIntValue);
        sb2.append(" 个字");
        final String strRelease = StringBuilderCache.release(sb2);
        editText.addTextChangedListener(new LengthLimitTextWatcher(editText, iIntValue, strRelease) { // from class: X.10aP
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                boolean z;
                AppCompatImageView appCompatImageView2 = c05nz.LIZLLL;
                if (editable != null && editable.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                ViewExtentionKt.LIZIZ(appCompatImageView2, !z);
            }
        });
        Keva kevaLIZ = C430101f6.LIZ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("greet_content_");
        sb3.append((String) null);
        String strRelease2 = StringBuilderCache.release(sb3);
        String str = "";
        String string = kevaLIZ.getString(strRelease2, "");
        if (string != null) {
            str = string;
        }
        editText.setText(LIZIZ(iIntValue, str));
        editText.setSelection(editText.length());
        editText.setHintTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(AppContextManager.INSTANCE.getApplicationContext(), R.color.__res_0x7f060192));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
    }
}
