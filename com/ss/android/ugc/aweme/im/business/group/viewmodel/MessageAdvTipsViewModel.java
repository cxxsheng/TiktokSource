package com.ss.android.ugc.aweme.im.business.group.viewmodel;

import X.C1729600v07;
import X.C1745020vOz;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C2065207wF;
import X.C332801At;
import X.C397250Fb6;
import android.app.Activity;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.im.core.utils.MsgExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.SpamMsgTextConfig;
import com.ss.android.ugc.aweme.im.business.group.viewmodel.MessageAdvTipsViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS225S0300000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MessageAdvTipsViewModel extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(255));

    public static String Zk1(Message message) {
        if (message == null) {
            return "";
        }
        if (message.getMsgType() == 7) {
            return "text";
        }
        if (message.getMsgType() != 27 && message.getMsgType() != 2) {
            return "";
        }
        return "pic";
    }

    public static boolean Yk1(Message msg, SessionInfo sessionInfo) {
        Integer numLIZIZ;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (MsgExtKt.LIZIZ(msg)) {
            return false;
        }
        String extValue = msg.getExtValue("a:ban_spam_msg_tips");
        if ((extValue == null || !extValue.equals(C332801At.LIZ().LIZIZ)) && !C332801At.LIZ().LIZJ) {
            String str = msg.getExt().get("a:spam_msg");
            Map mapLIZ = SpamMsgTextConfig.LIZ();
            if (mapLIZ == null || mapLIZ.isEmpty()) {
                return false;
            }
            C2065207wF c2065207wF = (C2065207wF) SpamMsgTextConfig.LIZ().get(str);
            if ((sessionInfo instanceof GroupSessionInfo) && C1729600v07.LJJJI(msg) && c2065207wF != null && (numLIZIZ = c2065207wF.LIZIZ()) != null && numLIZIZ.intValue() == 1 && StringUtilKt.isNotNullOrEmpty(c2065207wF.LIZ())) {
                return GroupConfigsManager.LJJII((GroupSessionInfo) sessionInfo);
            }
        }
        return false;
    }

    public final void al1(Message message, String str) {
        if (str == null || message == null || ((Set) this.a.getValue()).contains(str)) {
            return;
        }
        ((Set) this.a.getValue()).add(str);
        long sender = message.getSender();
        String strZk1 = Zk1(message);
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIJJLI(sender, "user_id");
        c1849320y7D.LJJIFFI("ad_type", strZk1);
        C1866710yZG.LJFF("group_ad_notice_show", c1849320y7D.builder());
    }

    public final void bl1(Activity activity, final Message message, SessionInfo sessionInfo) {
        long sender;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (message != null) {
            sender = message.getSender();
        } else {
            sender = -1;
        }
        String strZk1 = Zk1(message);
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIJJLI(sender, "user_id");
        c1849320y7D.LJJIFFI("ad_type", strZk1);
        C1866710yZG.LJFF("group_ad_notice_click", c1849320y7D.builder());
        if (message == null) {
            return;
        }
        String conversationId = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        int iLIZIZ = C397250Fb6.LIZIZ(conversationId, String.valueOf(message.getSender()));
        GroupRole groupRole = GroupRole.MANAGER;
        if (iLIZIZ == groupRole.getValue() && (sessionInfo instanceof GroupSessionInfo) && ((GroupSessionInfo) sessionInfo).getGroupRole() == groupRole.getValue()) {
            C1745020vOz.LJII(activity, R.string.__res_0x7f114729, 0, 12);
            return;
        }
        if (iLIZIZ == GroupRole.OWNER.getValue()) {
            C1745020vOz.LJII(activity, R.string.__res_0x7f112c3b, 0, 12);
            return;
        }
        View viewInflate = LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d1b9d, (ViewGroup) null);
        RelativeLayout relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.pj__res_0x7f0a67ac);
        final ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dh3);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2ge_res_0x7f0ab90b);
        relativeLayout.setClickable(true);
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        String conversationId2 = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
        long sender2 = message.getSender();
        message.getSecSender();
        GroupMemberManager.LJIIIIZZ(sender2, new ALambdaS225S0300000_2(dmtTextView, relativeLayout, imageView, 8), conversationId2, "MessageAdvTipsViewModel");
        DmtDialog.Builder builder = new DmtDialog.Builder(activity);
        builder.setCustomView(viewInflate);
        builder.setPositiveButton(R.string.__res_0x7f113d5f, new DialogInterface.OnClickListener() { // from class: X.0FXD
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                C1745320vPT.LIZ().LJIIIZ(message, new IRequestListener<Message>() { // from class: X.05OD
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Message message2) {
                        IMLog.i("reCall Adv Msg onSuccess ");
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114529, 0, 12);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("reCall Adv Msg error ");
                        sb.append(iMError);
                        IMLog.i(StringBuilderCache.release(sb));
                    }
                });
                if (imageView.isSelected()) {
                    MessageAdvTipsViewModel messageAdvTipsViewModel = this;
                    Message message2 = message;
                    messageAdvTipsViewModel.getClass();
                    String conversationId3 = message2.getConversationId();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(message2.getSender()));
                    GroupMemberManager groupMemberManager2 = GroupMemberManager.LIZ;
                    GroupMemberManager.LJJIFFI(conversationId3, arrayList, null, new IRequestListener<List<? extends Member>>() { // from class: X.0FE2
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(List<? extends Member> list) {
                            IMLog.i("kickOutRemember onSuccess ");
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114529, 0, 12);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("kickOutRemember the error ");
                            sb.append(iMError);
                            sb.append(' ');
                            IMLog.i(StringBuilderCache.release(sb));
                        }
                    });
                }
                boolean zIsSelected = imageView.isSelected();
                C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D2.LJIL(zIsSelected ? 1 : 0, "is_kick_out");
                C1866710yZG.LJFF("group_ad_msg_recall", c1849320y7D2.builder());
            }
        });
        builder.setNegativeButton(R.string.__res_0x7f113bee, new DialogInterface.OnClickListener() { // from class: X.0Mdo
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
            }
        });
        builder.create().showDmtDialog();
    }
}
