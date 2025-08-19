package com.ss.android.ugc.aweme.profile.ui.widget;

import O.O;
import X.C1378805Lb;
import X.C19311210a3;
import X.C19391710n2;
import X.C19427110sk;
import X.InterfaceC1745510vPm;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.UserVerify;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class FollowAskDialog extends AppCompatDialog {
    public static final C19427110sk Companion = new Object() { // from class: X.10sk
    };
    public final Context dialogContext;
    public final String enterFrom;
    public boolean hasConfirm;
    public final User user;

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        if (!this.hasConfirm) {
            C19311210a3.LIZ(this.enterFrom, "cancel", this.user.getUid());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0xdm] */
    public final void send(String str) {
        String string;
        if (str != null && (string = StringsKt__StringsKt.trimStart((CharSequence) str).toString()) != null && string.length() != 0) {
            C19311210a3.LIZ(this.enterFrom, "send", this.user.getUid());
            this.hasConfirm = true;
            dismiss();
            ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMessageService().LJIJI(this.user.getUid(), string, new InterfaceC1745510vPm() { // from class: X.0xdm
                @Override // X.InterfaceC1745510vPm
                public final void onSendSuccess() {
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    DmtToast.makeNeutralToast(applicationContext, applicationContext.getString(R.string.__res_0x7f11701a)).show();
                }

                @Override // X.InterfaceC1745510vPm
                public final void LIZ(String str2) {
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    if (str2 != null && str2.length() != 0) {
                        DmtToast.makeNegativeToast(applicationContext, str2).show();
                    } else {
                        DmtToast.makeNegativeToast(applicationContext, applicationContext.getString(R.string.__res_0x7f117019)).show();
                    }
                }
            });
            return;
        }
        DmtToast.makeNegativeToast(this.dialogContext, getContext().getString(R.string.__res_0x7f117016)).show();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d2a4e);
        setCanceledOnTouchOutside(false);
        TextView textView = (TextView) findViewById(R.id._2zh_res_0x7f0abc10);
        final EditText editText = (EditText) findViewById(R.id.hwt);
        View viewFindViewById = findViewById(R.id.a5c);
        View viewFindViewById2 = findViewById(R.id.uec);
        AvatarImageWithVerify avatarImageWithVerify = (AvatarImageWithVerify) findViewById(R.id.iv_avatar);
        View viewFindViewById3 = findViewById(R.id.pcw);
        boolean z = true;
        String string = this.dialogContext.getString(R.string.__res_0x7f116d09, this.user.getNickname());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String strLJJIIJ = C19391710n2.LIZIZ.LJJIIJ(this.user);
        if (this.user.getFollowVerifyStatus() != 1 || TextUtils.isEmpty(strLJJIIJ)) {
            z = false;
            strLJJIIJ = this.dialogContext.getString(R.string.__res_0x7f116d06);
            Intrinsics.checkNotNull(strLJJIIJ);
        }
        new StringBuilder();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(O.C(string, strLJJIIJ));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.dialogContext, R.color.TextReverse2)), 0, string.length(), 17);
        if (textView != null) {
            textView.setText(spannableStringBuilder);
        }
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS16S0200000_2(this, editText, 915));
        }
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 3578));
        }
        if (z) {
            if (editText != null) {
                editText.setHint(R.string.__res_0x7f116d08);
                TimonTransmit.android_view_View_postDelayed(editText, new Runnable() { // from class: X.0gGN
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        editText.requestFocus();
                        KeyboardUtils.openKeyboardImplicit(editText);
                    }
                }, 200L);
                editText.addTextChangedListener(new C1378805Lb(editText));
            }
        } else {
            if (editText != null) {
                editText.setText(R.string.__res_0x7f116d07);
                editText.clearFocus();
            }
            if (viewFindViewById3 != null) {
                viewFindViewById3.requestFocus();
            }
            if (editText != null) {
                editText.addTextChangedListener(new C1378805Lb(editText));
            }
        }
        UserVerify userVerify = new UserVerify(this.user.getAvatarThumb(), this.user.getCustomVerify(), this.user.getEnterpriseVerifyReason(), Integer.valueOf(this.user.getVerificationType()), this.user.getWeiboVerify(), null);
        if (avatarImageWithVerify != null) {
            avatarImageWithVerify.setUserData(userVerify);
        }
        C19311210a3.LIZ(this.enterFrom, "click", this.user.getUid());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowAskDialog(Context dialogContext, User user, String enterFrom) {
        super(dialogContext);
        Intrinsics.checkNotNullParameter(dialogContext, "dialogContext");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.dialogContext = dialogContext;
        this.user = user;
        this.enterFrom = enterFrom;
    }
}
