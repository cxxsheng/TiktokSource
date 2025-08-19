package com.ss.android.ugc.aweme.fund.transfer.schema;

import X.C0MRZ;
import X.C1745320vPT;
import X.C1AXJ;
import X.C572810MRw;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class OpenTransferRoute extends BaseActionbarRoute {
    public static final C572810MRw Companion = new Object() { // from class: X.0MRw
    };

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(final Context context, String url, Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenTransferRoute context: ");
        if (context != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C0MRZ.LIZ("OpenTransferRoute", StringBuilderCache.release(sb));
        if (context == null) {
            return Boolean.FALSE;
        }
        final String param = getParam("order_id");
        final String str = "";
        if (param == null) {
            param = "";
        }
        final String param2 = getParam("conversation_id");
        String param3 = getParam("client_message_id");
        String param4 = getParam("tea_source");
        if (param4 != null) {
            str = param4;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("OpenTransferRoute: ");
        sb2.append(param);
        sb2.append(", ");
        sb2.append(param2);
        sb2.append(", ");
        sb2.append(param3);
        C0MRZ.LIZ("OpenTransferRoute", StringBuilderCache.release(sb2));
        final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.fund.transfer.schema.OpenTransferRoute$doAction$openTransferWithoutMsg$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String str2 = param2;
                if (str2 != null && StringExtKt.isNotNullOrEmpty(str2) && str2 != null) {
                    Context context2 = context;
                    String str3 = param;
                    String str4 = str;
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    C1AXJ.LIZIZ((FragmentActivity) context2, null, str3, str4, str2, "", null);
                } else {
                    String str5 = param;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("conversationId is empty, orderId: ");
                    sb3.append(str5);
                    C0MRZ.LIZIZ("OpenTransferRoute", StringBuilderCache.release(sb3));
                }
                return Unit.INSTANCE;
            }
        };
        if (param3 != null) {
            C1745320vPT.LIZ().LJIIIIZZ(param2, param3, new IRequestListener<Message>() { // from class: X.0MRa
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    function0.invoke();
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Message message) {
                    String content;
                    Message message2 = message;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("result: ");
                    if (message2 != null) {
                        content = message2.getContent();
                    } else {
                        content = null;
                    }
                    sb3.append(content);
                    C0MRZ.LIZJ("OpenTransferRoute", StringBuilderCache.release(sb3));
                    if (message2 != null) {
                        Context context2 = context;
                        String str2 = param;
                        String str3 = str;
                        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                        C1AXJ.LIZIZ((FragmentActivity) context2, message2, str2, str3, "", "", null);
                        return;
                    }
                    function0.invoke();
                }
            });
        }
        return Boolean.TRUE;
    }
}
