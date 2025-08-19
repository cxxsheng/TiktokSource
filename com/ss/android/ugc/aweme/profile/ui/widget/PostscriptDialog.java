package com.ss.android.ugc.aweme.profile.ui.widget;

import X.C1378805Lb;
import X.C1754620veT;
import X.C19311210a3;
import X.C19449510wM;
import X.C19449610wN;
import X.C19449910wQ;
import X.InterfaceC1863300yTl;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.AContinuationS97S1100000_38;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.profile.api.PostscriptApi;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class PostscriptDialog extends AppCompatDialog {
    public static final C19449910wQ Companion = new Object() { // from class: X.10wQ
    };
    public final Context dialogContext;
    public boolean hasConfirm;
    public final User user;

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        HomepageCommonService.LJII().LJJJ(false);
        if (!this.hasConfirm) {
            C19311210a3.LIZIZ("cancel", this.user.getUid());
        }
    }

    public final void send(String str) {
        String string;
        if (str != null && (string = StringsKt__StringsKt.trimStart((CharSequence) str).toString()) != null && string.length() != 0) {
            C19311210a3.LIZIZ("send", this.user.getUid());
            InterfaceC1863300yTl mobService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMobService();
            String uid = this.user.getUid();
            String strValueOf = String.valueOf(this.user.getFollowStatus());
            mobService.getClass();
            String strLIZJ = C1754620veT.LIZJ(uid);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("chat_type", "private");
            eventMapBuilderNewBuilder.appendParam("conversation_id", strLIZJ);
            eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
            String str2 = "";
            eventMapBuilderNewBuilder.appendParam("process_id", "");
            eventMapBuilderNewBuilder.appendParam(PushMessageHelper.MESSAGE_TYPE, "text");
            eventMapBuilderNewBuilder.appendParam("is_resend", 0);
            eventMapBuilderNewBuilder.appendParam("relation_tag", strValueOf);
            eventMapBuilderNewBuilder.appendParam("enter_from", "message");
            eventMapBuilderNewBuilder.appendParam("send_from_share", ProfileManager.VERSION);
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_follow_post");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("send_message", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.service.ImMobServiceExtImpl", "com.ss.android.ugc.aweme.im.sdk.service.ImMobServiceExtImpl", "logSendPostscriptMsg", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
            PostscriptApi.RealApi realApi = PostscriptApi.LIZ;
            String uid2 = this.user.getUid();
            if (uid2 != null) {
                str2 = uid2;
            }
            PostscriptApi.LIZ(str2, string).continueWith(new AContinuationS97S1100000_38(this, string, 0), Task.UI_THREAD_EXECUTOR);
            this.hasConfirm = true;
            dismiss();
            return;
        }
        DmtToast.makeNegativeToast(this.dialogContext, getContext().getString(R.string.__res_0x7f117016)).show();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        String string;
        String str;
        String str2;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d2a61);
        setCanceledOnTouchOutside(false);
        TextView textView = (TextView) findViewById(R.id._2zi_res_0x7f0abc11);
        final EditText editText = (EditText) findViewById(R.id.hx4);
        final View viewFindViewById = findViewById(R.id.uef);
        View viewFindViewById2 = findViewById(R.id.uec);
        View viewFindViewById3 = findViewById(R.id.ued);
        int gender = this.user.getGender();
        if (gender != 1) {
            if (gender != 2) {
                string = "";
            } else {
                string = this.dialogContext.getResources().getString(R.string.__res_0x7f117015);
            }
        } else {
            string = this.dialogContext.getResources().getString(R.string.__res_0x7f117018);
        }
        Intrinsics.checkNotNull(string);
        String nickname = this.user.getNickname();
        String string2 = this.dialogContext.getResources().getString(R.string.__res_0x7f117012, nickname, string);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        if (nickname == null) {
            str = "";
        } else {
            str = nickname;
        }
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string2, str, 0, false, 6, (Object) null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string2);
        StyleSpan styleSpan = new StyleSpan(1);
        if (nickname == null) {
            str2 = "";
        } else {
            str2 = nickname;
        }
        spannableStringBuilder.setSpan(styleSpan, iIndexOf$default, str2.length() + iIndexOf$default, 17);
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.dialogContext, R.color.TextReverse));
        if (nickname == null) {
            nickname = "";
        }
        spannableStringBuilder.setSpan(foregroundColorSpan, iIndexOf$default, nickname.length() + iIndexOf$default, 17);
        if (textView != null) {
            textView.setText(spannableStringBuilder);
        }
        String str3 = C19449510wM.LIZIZ;
        String string3 = C19449610wN.LIZ().LIZ.getString("last_send_postscript_text", "");
        if (string3 != null && string3.length() != 0) {
            if (editText != null) {
                editText.setText(string3);
                editText.setSelection(string3.length());
                TimonTransmit.android_view_View_post(editText, new Runnable() { // from class: X.10wO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        editText.requestFocus();
                    }
                });
            }
        } else {
            if (editText != null) {
                editText.clearFocus();
            }
            if (viewFindViewById3 != null) {
                viewFindViewById3.requestFocus();
            }
        }
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS16S0200000_2(this, editText, 916));
        }
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 3581));
        }
        if (editText != null) {
            editText.addTextChangedListener(new C1378805Lb(editText));
            editText.addTextChangedListener(new TextWatcher() { // from class: X.0Qex
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    boolean z;
                    View view = viewFindViewById;
                    if (view != null) {
                        if (String.valueOf(editable).length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        view.setEnabled(z);
                    }
                }
            });
        }
        HomepageCommonService.LJII().LJJJ(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostscriptDialog(Context dialogContext, User user) {
        super(dialogContext);
        Intrinsics.checkNotNullParameter(dialogContext, "dialogContext");
        Intrinsics.checkNotNullParameter(user, "user");
        this.dialogContext = dialogContext;
        this.user = user;
    }
}
