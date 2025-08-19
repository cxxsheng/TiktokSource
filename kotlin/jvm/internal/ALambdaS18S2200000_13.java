package kotlin.jvm.internal;

import X.C1445005eP;
import X.C1849320y7D;
import X.C1866710yZG;
import android.content.Context;
import com.bytedance.android.format.utils.AiPlayUtils;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.system.SystemCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.SystemViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.NewShootTogetherHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes6.dex */
public class ALambdaS18S2200000_13 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS18S2200000_13 aLambdaS18S2200000_13, Object obj) {
        Function0 it = (Function0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        NewShootTogetherHelper.LIZLLL((Message) aLambdaS18S2200000_13.l3, (NewShootTogetherContent) aLambdaS18S2200000_13.l2, aLambdaS18S2200000_13.s0, aLambdaS18S2200000_13.s1, "i_know");
        it.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS18S2200000_13 aLambdaS18S2200000_13, Object obj) {
        Long it = (Long) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1445005eP c1445005eP = (C1445005eP) ((Ref.ObjectRef) aLambdaS18S2200000_13.l2).element;
        if (c1445005eP != null) {
            c1445005eP.LIZ.hidePopupToast();
        }
        return AiPlayUtils.LIZ((Context) aLambdaS18S2200000_13.l3, aLambdaS18S2200000_13.s1, aLambdaS18S2200000_13.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS18S2200000_13 aLambdaS18S2200000_13, Object obj) {
        String uid;
        String str;
        String conversationId;
        IMUser singleChatFromUser;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("continued_chat_type", aLambdaS18S2200000_13.s0);
        c1849320y7D.LJJIFFI("notice_type", aLambdaS18S2200000_13.s0);
        SessionInfo sessionInfo = ((SystemCellUI) aLambdaS18S2200000_13.l3).mSessionInfo;
        if (sessionInfo != null && (singleChatFromUser = sessionInfo.getSingleChatFromUser()) != null) {
            uid = singleChatFromUser.getUid();
        } else {
            uid = null;
        }
        c1849320y7D.LJJIFFI("to_user_id", uid);
        if (Intrinsics.areEqual((Boolean) aLambdaS18S2200000_13.l2, Boolean.TRUE)) {
            str = "group";
        } else {
            str = "private";
        }
        c1849320y7D.LJJIFFI("chat_type", str);
        SessionInfo sessionInfo2 = ((SystemCellUI) aLambdaS18S2200000_13.l3).mSessionInfo;
        if (sessionInfo2 == null || (conversationId = sessionInfo2.getConversationId()) == null) {
            conversationId = "";
        }
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("enter_from", aLambdaS18S2200000_13.s1);
        c1849320y7D.LJJIFFI("show_type", "notice");
        C1866710yZG.LJFF("continued_chat_notice_show", c1849320y7D.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS18S2200000_13 aLambdaS18S2200000_13, Object obj) {
        String uid;
        String str;
        String conversationId;
        IMUser singleChatFromUser;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("continued_chat_type", aLambdaS18S2200000_13.s0);
        c1849320y7D.LJJIFFI("notice_type", aLambdaS18S2200000_13.s0);
        SessionInfo sessionInfo = ((SystemViewHolder) aLambdaS18S2200000_13.l3).n4;
        if (sessionInfo != null && (singleChatFromUser = sessionInfo.getSingleChatFromUser()) != null) {
            uid = singleChatFromUser.getUid();
        } else {
            uid = null;
        }
        c1849320y7D.LJJIFFI("to_user_id", uid);
        if (Intrinsics.areEqual((Boolean) aLambdaS18S2200000_13.l2, Boolean.TRUE)) {
            str = "group";
        } else {
            str = "private";
        }
        c1849320y7D.LJJIFFI("chat_type", str);
        SessionInfo sessionInfo2 = ((SystemViewHolder) aLambdaS18S2200000_13.l3).n4;
        if (sessionInfo2 == null || (conversationId = sessionInfo2.getConversationId()) == null) {
            conversationId = "";
        }
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("enter_from", aLambdaS18S2200000_13.s1);
        c1849320y7D.LJJIFFI("show_type", "notice");
        C1866710yZG.LJFF("continued_chat_notice_show", c1849320y7D.builder());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S2200000_13(Message message, NewShootTogetherContent newShootTogetherContent, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l3 = message;
        this.l2 = newShootTogetherContent;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S2200000_13(String str, SystemViewHolder systemViewHolder, Boolean bool, String str2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l3 = systemViewHolder;
        this.l2 = bool;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS18S2200000_13(Ref.ObjectRef objectRef, Ref.ObjectRef<C1445005eP> objectRef2, Context context, String str, String str2) {
        super(1);
        this.$t = str2;
        this.l2 = objectRef;
        this.l3 = objectRef2;
        this.s1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S2200000_13(String str, SystemCellUI systemCellUI, Boolean bool, String str2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l3 = systemCellUI;
        this.l2 = bool;
        this.s1 = str2;
    }
}
