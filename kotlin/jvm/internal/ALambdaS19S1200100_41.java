package kotlin.jvm.internal;

import com.bytedance.im.core.internal.link.handler.conversation.RestoreDeletedConvListHandler;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DbUpdateConversationParam;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes37.dex */
public class ALambdaS19S1200100_41 extends Lambda implements Function0 {
    public final int $t;
    public long j3;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS19S1200100_41 aLambdaS19S1200100_41) {
        return Boolean.valueOf(((IMSdkContext) aLambdaS19S1200100_41.l1).LJIIIZ().LJIILLIIL().insertOrUpdateKV(((Conversation) aLambdaS19S1200100_41.l2).getConversationId(), aLambdaS19S1200100_41.s0, String.valueOf(aLambdaS19S1200100_41.j3)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS19S1200100_41 aLambdaS19S1200100_41) {
        return Boolean.valueOf(((IMSdkContext) aLambdaS19S1200100_41.l1).LJIIIZ().LJIILLIIL().insertOrUpdateKV(((Conversation) aLambdaS19S1200100_41.l2).getConversationId(), aLambdaS19S1200100_41.s0, String.valueOf(aLambdaS19S1200100_41.j3)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS19S1200100_41 aLambdaS19S1200100_41) {
        DbUpdateConversationParam.Builder builder = new DbUpdateConversationParam.Builder();
        builder.LIZJ = true;
        builder.LIZLLL = true;
        builder.LJ = true;
        builder.LJFF = true;
        builder.LJII = true;
        builder.LJIIIZ = true;
        builder.LJI = true;
        builder.LIZIZ = true;
        builder.LJIIJ = true;
        builder.LJIIIIZZ = true;
        if (aLambdaS19S1200100_41.j3 >= 0) {
            builder.LIZ = true;
        }
        boolean zLJJIJIL = ((RestoreDeletedConvListHandler) aLambdaS19S1200100_41.l2).getIMConversationDaoDelegate().LJJIJIL((Conversation) aLambdaS19S1200100_41.l1, builder.LIZ());
        RestoreDeletedConvListHandler restoreDeletedConvListHandler = (RestoreDeletedConvListHandler) aLambdaS19S1200100_41.l2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(RestoreDeletedConvListHandler.j);
        sb.append("_会话db更新_cid=");
        sb.append(aLambdaS19S1200100_41.s0);
        sb.append("_更新结果=");
        sb.append(zLJJIJIL);
        restoreDeletedConvListHandler.logi(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S1200100_41(IMSdkContext iMSdkContext, Conversation conversation, String str, long j, int i) {
        super(0);
        this.$t = i;
        this.l1 = iMSdkContext;
        this.l2 = conversation;
        this.s0 = str;
        this.j3 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S1200100_41(long j, RestoreDeletedConvListHandler restoreDeletedConvListHandler, Conversation conversation, String str, int i) {
        super(0);
        this.$t = i;
        this.j3 = j;
        this.l2 = restoreDeletedConvListHandler;
        this.l1 = conversation;
        this.s0 = str;
    }
}
