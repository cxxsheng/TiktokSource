package kotlin.jvm.internal;

import X.C0FF8;
import X.C0LKR;
import X.C13323053e;
import X.C1754270vdu;
import android.content.Context;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes54.dex */
public class ALambdaS11S1100100_8 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S1100100_8 aLambdaS11S1100100_8, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C13323053e c13323053e = (C13323053e) aLambdaS11S1100100_8.l1;
        long j = aLambdaS11S1100100_8.j2;
        String str = aLambdaS11S1100100_8.s0;
        if (str == null) {
            str = "";
        }
        c13323053e.getClass();
        if (j <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("jumpToChatPage fail cause uid:");
            sb.append(j);
            sb.append(",sec:");
            sb.append(str);
            IMLog.e("SubscriptionMessage", StringBuilderCache.release(sb));
        } else {
            C0FF8 c0ff8 = new C0FF8();
            String strValueOf = String.valueOf(j);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZ = strValueOf;
            userRequestParam.LIZIZ = str;
            UserRequestParam userRequestParam2 = c0ff8.LIZ;
            userRequestParam2.LJ = "SubscriptionCardViewHolder-jumpToChatPage";
            IMUserRepository.LJIILJJIL(userRequestParam2, new ALambdaS11S1100100_8(c13323053e, j, str, 1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S1100100_8 aLambdaS11S1100100_8, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            C13323053e c13323053e = (C13323053e) aLambdaS11S1100100_8.l1;
            long j = aLambdaS11S1100100_8.j2;
            IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
            Context context = c13323053e.itemView.getContext();
            C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
            c0lkr.LIZIZ = String.valueOf(j);
            c0lkr.LJI = "subscription_message_box";
            c0lkr.LJII = "subscription_message_box";
            EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
            businessExtra.setEnterFromEnum(24);
            businessExtra.setRelationTag(Integer.valueOf(iMUser.getFollowerStatus()));
            c0lkr.LJIIIIZZ = businessExtra;
            iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
        } else {
            long j2 = aLambdaS11S1100100_8.j2;
            String str = aLambdaS11S1100100_8.s0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onQueryResult fail cause user is null,uid:");
            sb.append(j2);
            sb.append(",sec:");
            sb.append(str);
            IMLog.e("SubscriptionMessage", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S1100100_8(C13323053e c13323053e, long j, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c13323053e;
        this.j2 = j;
        this.s0 = str;
    }
}
