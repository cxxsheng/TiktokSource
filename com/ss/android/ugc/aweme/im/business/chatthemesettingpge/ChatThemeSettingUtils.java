package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import X.C0FF8;
import X.C0FQE;
import X.C1707880uR5;
import X.C1750190vXK;
import X.C1754620veT;
import X.C552920Lfb;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.alert.StyleController;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceExp;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ChatThemeSettingUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static IMUser LIZJ(Conversation conversation) {
        if (conversation == null || !conversation.isSingleChat()) {
            return null;
        }
        long jLJ = C1754620veT.LJ(conversation.getConversationId());
        String strLJIJ = ConversationExtKt.LJIJ(conversation);
        C0FF8 c0ff8 = new C0FF8();
        String strValueOf = String.valueOf(jLJ);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = strValueOf;
        userRequestParam.LIZIZ = strLJIJ;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "chatThemeSetting";
        return IMUserRepository.LJIILJJIL(userRequestParam2, null);
    }

    public static boolean LIZ(Conversation conversation) {
        boolean z;
        boolean z2;
        boolean z3;
        if (conversation == null || !conversation.isSingleChat()) {
            return false;
        }
        IMUser iMUserLIZJ = LIZJ(conversation);
        if (iMUserLIZJ != null && iMUserLIZJ.getFollowStatus() == 2) {
            z = true;
        } else {
            z = false;
        }
        if (C0FQE.LIZIZ().isUserEnterprise() || (iMUserLIZJ != null && iMUserLIZJ.isEnterprise())) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (iMUserLIZJ != null && (iMUserLIZJ.isBlock() || iMUserLIZJ.isBlocked())) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z || z3 || z2) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(X.InterfaceC559030LpS r4, java.lang.String r5) {
        /*
            java.lang.String r0 = "builder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            X.14qf r0 = X.C1723450uqC.LIZ()
            com.bytedance.im.core.model.Conversation r3 = r0.LJII(r5)
            if (r3 == 0) goto L35
            boolean r1 = r3.isSingleChat()
            r0 = 1
            if (r1 != r0) goto L35
        L16:
            java.lang.String r2 = "chat_type"
            if (r0 == 0) goto L37
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = LIZJ(r3)
            if (r0 == 0) goto L33
            int r0 = r0.getFollowStatus()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L28:
            java.lang.String r0 = "relation_tag"
            r4.LJI(r1, r0)
            java.lang.String r0 = "private"
            r4.LJJIFFI(r2, r0)
            return
        L33:
            r1 = 0
            goto L28
        L35:
            r0 = 0
            goto L16
        L37:
            java.lang.String r0 = "group"
            r4.LJJIFFI(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeSettingUtils.LIZIZ(X.0LpS, java.lang.String):void");
    }

    public static PopupToast LJ(Context context, Function1 cancelAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cancelAction, "cancelAction");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1cfb, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.text);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            C1707880uR5.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        PopupToast popupToast = new PopupToast(context, viewInflate);
        popupToast.allowClickable();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.c_x_res_0x7f0a19ab);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS16S0200000_2(cancelAction, popupToast, 650));
            ViewExtensionsKt.expandTouchArea(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, UnitUtils.dp2px(44.0d));
        }
        popupToast.LIZLLL.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0LjW
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return i == 4;
            }
        });
        popupToast.showToast();
        return popupToast;
    }

    public static void LIZLLL(Context context, final boolean z, Function1 confirmAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(confirmAction, "confirmAction");
        IMKevaConfig.Companion.getClass();
        int chatThemeConfirmDialogCount = C1750190vXK.LIZ().getChatThemeConfirmDialogCount();
        if (chatThemeConfirmDialogCount < ((C552920Lfb) IMChatThemeEntranceExp.LIZIZ.getValue()).LIZLLL()) {
            C1750190vXK.LIZ().setChatThemeConfirmDialogCount(chatThemeConfirmDialogCount + 1);
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
            duxAlertDialogBuilder.body(new StyleController() { // from class: X.03n5
                @Override // com.bytedance.dux.dialog.alert.StyleController
                public final void attachToDialog(DuxAlertDialog dialog) {
                    Intrinsics.checkNotNullParameter(dialog, "dialog");
                }

                @Override // com.bytedance.dux.dialog.alert.StyleController
                public final void attachToParent(Context context2, FrameLayout parent) throws Throwable {
                    int i;
                    int i2;
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    boolean z2 = z;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context2), R.layout.__res_0x7f0d1a94, parent, false);
                    if (z2) {
                        i = R.string.__res_0x7f113ced;
                    } else {
                        i = R.string.__res_0x7f113cee;
                    }
                    String string = context2.getString(i);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    Object[] objArr = new Object[1];
                    if (z2) {
                        i2 = R.string.__res_0x7f114ced;
                    } else {
                        i2 = R.string.__res_0x7f114cfb;
                    }
                    objArr[0] = context2.getString(i2);
                    String string2 = context2.getString(R.string.__res_0x7f113ce6, objArr);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.v0__res_0x7f0a901a);
                    if (textView != null) {
                        textView.setText(string);
                    }
                    TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fv0);
                    if (textView2 != null) {
                        textView2.setText(string2);
                    }
                    parent.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new FrameLayout.LayoutParams(-1, -2));
                }
            });
            duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f113cf2, new ALambdaS939S0100000_2(confirmAction, (Function1<? super Boolean, Unit>) 41));
            duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f113cf1, new ALambdaS939S0100000_2(confirmAction, (Function1<? super Boolean, Unit>) 42));
            duxAlertDialogBuilder.show();
            return;
        }
        confirmAction.invoke(Boolean.TRUE);
    }
}
