package com.ss.android.ugc.aweme.im.group.impl.business.quit;

import X.C1723450uqC;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C398680FdP;
import X.InterfaceC393770FPg;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS228S1100000_8;
import kotlin.jvm.internal.ALambdaS940S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class LeaveGroupHelper {
    public static final LeaveGroupHelper LIZ = new LeaveGroupHelper();

    @JvmStatic
    public static final void LIZIZ(Context context, String str, String str2, Function0<Unit> function0) {
        String str3;
        Intrinsics.checkNotNullParameter(context, "context");
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.title(str);
        duxAlertDialogBuilder.horizontalButton();
        String string = context.getResources().getString(R.string.__res_0x7f111201);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        duxAlertDialogBuilder.positiveButton(string, new ALambdaS940S0100000_3(function0, (Function0<Unit>) 30));
        duxAlertDialogBuilder.show();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str2);
        List<InterfaceC393770FPg> list = C398680FdP.LIZ;
        if (conversationLJII != null && conversationLJII.isDissolved()) {
            str3 = "show_disband_group_popup";
        } else {
            str3 = "show_remove_group_member_popup";
        }
        if (conversationLJII != null) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("conversation_id", conversationLJII.getConversationId());
            c1849320y7D.LJJIFFI("group_category", ConversationExtKt.LJJJI(conversationLJII));
            c1849320y7D.LJJIFFI("group_create_type", ConversationExtKt.LJJJJ(conversationLJII));
            c1849320y7D.LJJIFFI("group_create_type_new", ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII));
            String conversationId = conversationLJII.getConversationId();
            HashMap<String, String> map = new HashMap<>(c1849320y7D.builder());
            Iterator<InterfaceC393770FPg> it = C398680FdP.LIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZ(conversationId, map);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str3);
            sb.append(", conversationId = ");
            sb.append(conversationId);
            sb.append(", uploadMap=");
            sb.append(map);
            IMLog.i(StringBuilderCache.release(sb));
            C1866710yZG.LJFF(str3, map);
        }
    }

    public static final DuxAlertDialog LIZ(Conversation conversation, Context context, Function0<Unit> function0, String str, Context context2) {
        int role;
        Member member;
        if (conversation != null && (member = conversation.getMember()) != null) {
            role = member.getRole();
        } else {
            role = -1;
        }
        if (GroupConfigsManager.LIZLLL(conversation, role)) {
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context2);
            duxAlertDialogBuilder.title(context.getResources().getString(R.string.__res_0x7f11410a));
            duxAlertDialogBuilder.horizontalButton();
            String string = context.getResources().getString(R.string.__res_0x7f113bee);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, string, (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
            String string2 = context.getResources().getString(R.string.__res_0x7f113e4f);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            duxAlertDialogBuilder.positiveButton(string2, new ALambdaS228S1100000_8((Function0) function0, (Function0<Unit>) str, (String) 0));
            return duxAlertDialogBuilder.build();
        }
        DuxAlertDialogBuilder duxAlertDialogBuilder2 = new DuxAlertDialogBuilder(context2);
        duxAlertDialogBuilder2.title(context.getResources().getString(R.string.__res_0x7f11410a));
        duxAlertDialogBuilder2.horizontalButton();
        String string3 = context.getResources().getString(R.string.__res_0x7f113bee);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder2, string3, (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        String string4 = context.getResources().getString(R.string.__res_0x7f113e51);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        duxAlertDialogBuilder2.positiveButton(string4, new ALambdaS228S1100000_8((Function0) function0, (Function0<Unit>) str, (String) 1));
        return duxAlertDialogBuilder2.build();
    }
}
