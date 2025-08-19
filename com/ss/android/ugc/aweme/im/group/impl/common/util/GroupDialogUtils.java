package com.ss.android.ugc.aweme.im.group.impl.common.util;

import X.C1448405ex;
import X.C1723450uqC;
import X.C1726060uuP;
import X.C1833720xi3;
import X.C1848800y6N;
import X.C393560FOl;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.exp.IMPublicGroupAgreementSetting;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupDialogUtils {
    public static final GroupDialogUtils LIZ = new GroupDialogUtils();

    public static void LIZ(final Context context, final String conversationId, final String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        String str = C1848800y6N.LIZ;
        C1848800y6N.LJJLIIIIJ(enterFrom, conversationId, "show", null);
        C1448405ex c1448405ex = new C1448405ex(enterFrom, conversationId);
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.LJ(R.drawable.im_icon_group_agreement_dialog);
        duxAlertDialogBuilder.LJIILLIIL = 60;
        duxAlertDialogBuilder.LJIIZILJ = 60;
        duxAlertDialogBuilder.LJJIJLIJ = 1;
        Lazy lazy = IMPublicGroupAgreementSetting.LIZIZ;
        duxAlertDialogBuilder.title(((C393560FOl) lazy.getValue()).LIZIZ());
        duxAlertDialogBuilder.message(((C393560FOl) lazy.getValue()).LIZ());
        duxAlertDialogBuilder.body(c1448405ex);
        duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f113e66, new Function2<DialogInterface, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.im.group.impl.common.util.GroupDialogUtils$showGroupAgreementDialog$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(DialogInterface dialogInterface, Integer num) {
                num.intValue();
                Intrinsics.checkNotNullParameter(dialogInterface, "<unused var>");
                String str2 = C1848800y6N.LIZ;
                C1848800y6N.LJJLIIIIJ(enterFrom, conversationId, "click", "我知道了");
                return Unit.INSTANCE;
            }
        });
        duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f114cd9, new Function2<DialogInterface, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.im.group.impl.common.util.GroupDialogUtils$showGroupAgreementDialog$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(DialogInterface dialogInterface, Integer num) {
                String str2;
                Map mapLIZLLL;
                num.intValue();
                Intrinsics.checkNotNullParameter(dialogInterface, "<unused var>");
                String str3 = C1848800y6N.LIZ;
                C1848800y6N.LJJLIIIIJ(enterFrom, conversationId, "click", "查看公约");
                String strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(C1723450uqC.LIZ().LJII(conversationId));
                if (strLJJLIIIJLLLLLLLZ == null || (mapLIZLLL = C1833720xi3.LIZLLL(strLJJLIIIJLLLLLLLZ, "88")) == null || (str2 = (String) mapLIZLLL.get("schema")) == null) {
                    str2 = "https://fe.amemv.com/social/page/social_stable/pages/im/index.html";
                }
                C1726060uuP.LIZIZ(str2, "group_agreement_dialog");
                return Unit.INSTANCE;
            }
        });
        duxAlertDialogBuilder.show();
    }
}
