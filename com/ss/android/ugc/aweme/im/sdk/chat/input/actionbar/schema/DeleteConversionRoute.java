package com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema;

import X.C1723450uqC;
import X.C1754740vef;
import X.C1854550yFe;
import X.C1859610yNo;
import X.C1859620yNp;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS161S1200000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class DeleteConversionRoute extends BaseActionbarRoute {
    public String enterFrom;
    public String enterMethod;

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public List<String> checkMustHadParam() {
        return CollectionsKt__CollectionsJVMKt.listOf("conversation_id");
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void deleteConversation(final Context context, String str) {
        C1723450uqC.LIZ().LIZLLL(str, new IRequestListener<String>() { // from class: X.0Lt4
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                IMLog iMLog = IMLog.LIZ;
                C398470Fd4.LIZJ(context, error, true);
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(String str2) {
                IMLog iMLog = IMLog.LIZ;
                DuxToast.showText(C1740710vI2.LIZJ(), R.string.__res_0x7f113d9e);
                if (context instanceof Activity) {
                    if (C1754270vdu.LIZIZ().LJLJJL((Activity) context, false, true)) {
                        C1754270vdu.LIZIZ().LJZL((Activity) context);
                        return;
                    }
                    Context context2 = context;
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                    ((Activity) context2).finish();
                }
            }
        });
        new C1854550yFe();
        C1854550yFe.LJIIIIZZ(str);
    }

    private final void onDelete(Context context, String str) {
        String str2;
        boolean zIsStranger;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        String str3 = this.enterMethod;
        if (str3 == null) {
            str3 = "";
        }
        if (conversationLJII == null || !conversationLJII.isStranger()) {
            str2 = "";
        } else {
            str2 = "陌生人消息";
        }
        String str4 = this.enterFrom;
        if (str4 == null) {
            str4 = "";
        }
        if (conversationLJII != null) {
            zIsStranger = conversationLJII.isStranger();
        } else {
            zIsStranger = false;
        }
        C1859610yNo.LIZJ(new C1859620yNp("chat_delete_click", str3, "inner_message", str, str2, str4, "", zIsStranger, false, 1536));
        C1754740vef c1754740vef = C1754740vef.LIZ;
        String str5 = this.enterFrom;
        String str6 = this.enterMethod;
        ALambdaS161S1200000_34 aLambdaS161S1200000_34 = new ALambdaS161S1200000_34(this, context, str, 5);
        c1754740vef.getClass();
        C1754740vef.LIZLLL(context, str5, str6, 0, aLambdaS161S1200000_34);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context == null) {
            return Boolean.FALSE;
        }
        String param = getParam("conversation_id");
        String param2 = getParam("enter_method");
        if (param2 == null) {
            param2 = "action_bar";
        }
        this.enterMethod = param2;
        String param3 = getParam("enter_from");
        if (param3 == null) {
            param3 = "message_chat";
        }
        this.enterFrom = param3;
        if (param != null) {
            onDelete(context, param);
        }
        return Boolean.TRUE;
    }
}
