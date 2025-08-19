package kotlin.jvm.internal;

import android.os.Message;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.comment.presenter.CommentFetchModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes18.dex */
public class ALambdaS9S0100200_24 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public long j2;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S0100200_24 aLambdaS9S0100200_24, Object obj) throws JSONException {
        CommentItemList commentItemList = (CommentItemList) obj;
        ((CommentFetchModel) aLambdaS9S0100200_24.l0).LJJIIZI(commentItemList, aLambdaS9S0100200_24.j1, aLambdaS9S0100200_24.j2);
        Message messageObtainMessage = ((CommentFetchModel) aLambdaS9S0100200_24.l0).mHandler.obtainMessage(0);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        messageObtainMessage.obj = commentItemList;
        ((CommentFetchModel) aLambdaS9S0100200_24.l0).mHandler.sendMessage(messageObtainMessage);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S0100200_24 aLambdaS9S0100200_24, Object obj) throws JSONException {
        CommentItemList commentItemList = (CommentItemList) obj;
        ((CommentFetchModel) aLambdaS9S0100200_24.l0).LJJIIZI(commentItemList, aLambdaS9S0100200_24.j1, aLambdaS9S0100200_24.j2);
        Message messageObtainMessage = ((CommentFetchModel) aLambdaS9S0100200_24.l0).mHandler.obtainMessage(0);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        messageObtainMessage.obj = commentItemList;
        ((CommentFetchModel) aLambdaS9S0100200_24.l0).mHandler.sendMessage(messageObtainMessage);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S0100200_24(CommentFetchModel commentFetchModel, long j, long j2, int i) {
        super(1);
        this.$t = i;
        this.l0 = commentFetchModel;
        this.j1 = j;
        this.j2 = j2;
    }
}
