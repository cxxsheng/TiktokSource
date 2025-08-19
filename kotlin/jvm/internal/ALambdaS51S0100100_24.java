package kotlin.jvm.internal;

import X.C1050020dK1;
import android.os.Message;
import com.ss.android.ugc.aweme.comment.presenter.CommentFetchModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes18.dex */
public class ALambdaS51S0100100_24 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS51S0100100_24 aLambdaS51S0100100_24, Object obj) throws JSONException {
        CommentFetchModel commentFetchModel = (CommentFetchModel) aLambdaS51S0100100_24.l0;
        long j = aLambdaS51S0100100_24.j1;
        commentFetchModel.getClass();
        CommentFetchModel.LJJIJIIJIL(j);
        Message messageObtainMessage = ((CommentFetchModel) aLambdaS51S0100100_24.l0).mHandler.obtainMessage(0);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        messageObtainMessage.obj = (Throwable) obj;
        ((CommentFetchModel) aLambdaS51S0100100_24.l0).mHandler.sendMessage(messageObtainMessage);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS51S0100100_24 aLambdaS51S0100100_24, Object obj) throws JSONException {
        CommentFetchModel commentFetchModel = (CommentFetchModel) aLambdaS51S0100100_24.l0;
        long j = aLambdaS51S0100100_24.j1;
        commentFetchModel.getClass();
        CommentFetchModel.LJJIJIIJIL(j);
        Message messageObtainMessage = ((CommentFetchModel) aLambdaS51S0100100_24.l0).mHandler.obtainMessage(0);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        messageObtainMessage.obj = (Throwable) obj;
        ((CommentFetchModel) aLambdaS51S0100100_24.l0).mHandler.sendMessage(messageObtainMessage);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS51S0100100_24 r8, java.lang.Object r9) {
        /*
            com.ss.android.ugc.aweme.comment.model.DeleteCommentResponse r9 = (com.ss.android.ugc.aweme.comment.model.DeleteCommentResponse) r9
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.Object r3 = r8.l0
            X.0dK1 r3 = (X.C1050020dK1) r3
            java.lang.String r2 = r9.getCid()
            long r0 = r8.j1
            java.lang.String r9 = java.lang.String.valueOf(r0)
            r3.getClass()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "CommentEmbedDelete: onDeleteSuccess groupId:"
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = " cid"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1053000dOp.LJI(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto La8
            androidx.recyclerview.widget.RecyclerView r0 = r3.LJ
            androidx.recyclerview.widget.RecyclerView$Adapter r5 = r0.getAdapter()
            if (r5 == 0) goto La8
            X.0dK3 r0 = r3.LIZLLL
            java.util.List r4 = r0.getItems()
            kotlin.jvm.internal.ALambdaS75S1000000_24 r1 = new kotlin.jvm.internal.ALambdaS75S1000000_24
            r0 = 3
            r1.<init>(r2, r0)
            int r0 = X.C602602Gn.LIZ(r4, r1)
            if (r0 < 0) goto La8
            java.util.List r2 = kotlin.collections.CollectionsKt.toMutableList(r4)
            r2.remove(r0)
            com.ss.android.ugc.aweme.comment.service.embed.CommentEmbedDataCenter r0 = r3.LIZJ
            X.0dK6 r6 = r0.LIZIZ(r9)
            if (r6 == 0) goto L94
            int r0 = r6.LIZLLL
            if (r0 > 0) goto L94
            com.ss.android.ugc.aweme.comment.service.embed.CommentEmbedDataCenter r8 = r3.LIZJ
            r8.getClass()
            java.lang.String r0 = "groupId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            X.0dK6 r7 = r8.LIZIZ(r9)
            if (r7 == 0) goto Lbc
            X.0dJn r0 = r8.LIZIZ
            r0.getClass()
            java.util.HashMap<java.lang.String, java.util.List<com.ss.android.ugc.aweme.comment.model.Comment>> r0 = r0.LIZ
            java.lang.Object r1 = r0.get(r9)
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto Lab
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto Lab
            int r1 = r1.size()
            int r0 = r7.LIZLLL
            int r1 = r1 - r0
            if (r1 <= 0) goto Lbc
        L94:
            X.0dK3 r0 = r3.LIZLLL
            r0.LLILIL(r2)
            X.C1680806bL.LIZ(r5, r4, r2)
            androidx.recyclerview.widget.RecyclerView r0 = r3.LJ
            android.content.Context r1 = r0.getContext()
            r0 = 2131829561(0x7f112339, float:1.9292095E38)
            com.bytedance.dux.toast.DuxToast.showText(r1, r0)
        La8:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lab:
            java.util.HashMap<java.lang.String, java.lang.Boolean> r0 = r8.LJ
            java.lang.Object r0 = r0.get(r9)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto Lbc
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lbc
            goto L94
        Lbc:
            kotlin.jvm.internal.ALambdaS908S0100000_24 r1 = new kotlin.jvm.internal.ALambdaS908S0100000_24
            r0 = 237(0xed, float:3.32E-43)
            r1.<init>(r6, r0)
            X.C197301121g.LIZIZ(r2, r1)
            goto L94
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS51S0100100_24.invoke$2(kotlin.jvm.internal.ALambdaS51S0100100_24, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS51S0100100_24(CommentFetchModel commentFetchModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = commentFetchModel;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS51S0100100_24(C1050020dK1 c1050020dK1, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1050020dK1;
        this.j1 = j;
    }
}
