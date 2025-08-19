package kotlin.jvm.internal;

import X.C1720410ulI;
import X.C1720420ulJ;
import X.C1723450uqC;
import X.C1726050uuO;
import X.C1731290v2q;
import X.C1736770vBg;
import X.C1848800y6N;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ActionType;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.aggregationbar.AggregationBarLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.importantmsg.ImportantMsgTipsLogicNew;
import com.ss.android.ugc.aweme.im.business.chat.feature.topmsgdeprecated.TopMsgViewHolder;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public class ALambdaS6S1211000_34 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S1211000_34 aLambdaS6S1211000_34, Object obj) {
        C1720410ulI setState = (C1720410ulI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1720410ulI.LIZ(setState, false, aLambdaS6S1211000_34.i4, (C1720420ulJ) aLambdaS6S1211000_34.l1, aLambdaS6S1211000_34.s0, aLambdaS6S1211000_34.z3, ((ImportantMsgTipsLogicNew) aLambdaS6S1211000_34.l2).isLoadingMore, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S1211000_34 aLambdaS6S1211000_34, Object obj) {
        C1720410ulI setState = (C1720410ulI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        int i = aLambdaS6S1211000_34.i4;
        C1720420ulJ c1720420ulJ = (C1720420ulJ) aLambdaS6S1211000_34.l1;
        String title = aLambdaS6S1211000_34.s0;
        boolean z = aLambdaS6S1211000_34.z3;
        boolean z2 = ((ImportantMsgTipsLogicNew) aLambdaS6S1211000_34.l2).isLoadingMore;
        setState.getClass();
        Intrinsics.checkNotNullParameter(title, "title");
        return new C1720410ulI(true, i, c1720420ulJ, title, z, z2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS6S1211000_34 aLambdaS6S1211000_34, Object obj) {
        Integer numValueOf;
        String str;
        String str2;
        Member member;
        if (!((Boolean) obj).booleanValue()) {
            if (Intrinsics.areEqual(((TopMsgViewHolder) aLambdaS6S1211000_34.l2).LIZLLL().getText(), aLambdaS6S1211000_34.s0)) {
                ((TopMsgViewHolder) aLambdaS6S1211000_34.l2).LIZIZ(true);
            } else if (aLambdaS6S1211000_34.z3) {
                ((TopMsgViewHolder) aLambdaS6S1211000_34.l2).LJ(true);
                AggregationBarLogicApi aggregationBarLogicApi = ((TopMsgViewHolder) aLambdaS6S1211000_34.l2).LJII;
                if (aggregationBarLogicApi != null) {
                    aggregationBarLogicApi.onChildUpdated(0, aLambdaS6S1211000_34.i4 - 1);
                }
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(((Message) aLambdaS6S1211000_34.l1).getConversationId());
                String str3 = C1848800y6N.LIZ;
                String conversationId = ((Message) aLambdaS6S1211000_34.l1).getConversationId();
                String str4 = "";
                if (conversationId == null) {
                    conversationId = "";
                }
                String conversationId2 = ((Message) aLambdaS6S1211000_34.l1).getConversationId();
                if (conversationId2 != null) {
                    str4 = conversationId2;
                }
                String str5 = null;
                if (conversationLJII != null && (member = conversationLJII.getMember()) != null) {
                    numValueOf = Integer.valueOf(member.getRole());
                } else {
                    numValueOf = null;
                }
                int value = GroupRole.OWNER.getValue();
                if (numValueOf != null && numValueOf.intValue() == value) {
                    str = "owner";
                } else {
                    int value2 = GroupRole.MANAGER.getValue();
                    if (numValueOf != null && numValueOf.intValue() == value2) {
                        str = "manager";
                    } else {
                        str = "member";
                    }
                }
                int iLIZJ = C1731290v2q.LIZJ((Message) aLambdaS6S1211000_34.l1);
                Pair pairLIZJ = C1726050uuO.LIZJ((Message) aLambdaS6S1211000_34.l1);
                if (pairLIZJ != null) {
                    str2 = (String) pairLIZJ.getFirst();
                } else {
                    str2 = null;
                }
                Pair pairLIZJ2 = C1726050uuO.LIZJ((Message) aLambdaS6S1211000_34.l1);
                if (pairLIZJ2 != null) {
                    str5 = (String) pairLIZJ2.getSecond();
                }
                C1848800y6N.LLILII(iLIZJ, conversationId, "notice_banner", "top_cancel", str4, str, str2, str5);
                final Message message = (Message) aLambdaS6S1211000_34.l1;
                ActionType actionType = ActionType.CONV_TOP_MSG;
                final TopMsgViewHolder topMsgViewHolder = (TopMsgViewHolder) aLambdaS6S1211000_34.l2;
                C1736770vBg.LJIILJJIL(message, false, actionType, new IRequestListener<Long>() { // from class: X.0vc1
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Long l) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("success, topMsgId: ");
                        sb.append(l);
                        IMLog.i(StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("failure, topMsgId: ");
                        sb.append(message.getMsgId());
                        IMLog.LIZJ(StringBuilderCache.release(sb));
                        C1745020vOz.LJII(topMsgViewHolder.LIZ.getContext(), R.string.__res_0x7f112c3b, 0, 12);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S1211000_34(TopMsgViewHolder topMsgViewHolder, String str, boolean z, int i, Message message, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = topMsgViewHolder;
        this.s0 = str;
        this.z3 = z;
        this.i4 = i;
        this.l1 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S1211000_34(int i, C1720420ulJ c1720420ulJ, String str, boolean z, ImportantMsgTipsLogicNew importantMsgTipsLogicNew, int i2) {
        super(1);
        this.$t = i2;
        this.i4 = i;
        this.l1 = c1720420ulJ;
        this.s0 = str;
        this.z3 = z;
        this.l2 = importantMsgTipsLogicNew;
    }
}
