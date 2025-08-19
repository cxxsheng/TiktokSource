package kotlin.jvm.internal;

import com.bytedance.android.gamecp.business.comment.CommentReplyListView;
import com.bytedance.android.gamecp.business.comment.data.ReplyInfo;
import com.bytedance.android.gamecp.business.gamedetail.component.orderbutton.AudienceOrderEffect;
import com.bytedance.android.gamecp.host_api.model.user.IUser;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ALambdaS5S2201000_39 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S2201000_39 aLambdaS5S2201000_39, Object obj) {
        IUser it = (IUser) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AudienceOrderEffect.Companion.LJIIIZ(aLambdaS5S2201000_39.s0, (JSONObject) aLambdaS5S2201000_39.l2, (Long) aLambdaS5S2201000_39.l3, aLambdaS5S2201000_39.i4, aLambdaS5S2201000_39.s1);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b8 A[LOOP:0: B:46:0x00b8->B:53:0x00da, LOOP_START, PHI: r4
      0x00b8: PHI (r4v5 int) = (r4v4 int), (r4v6 int) binds: [B:45:0x00b6, B:53:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS5S2201000_39 r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS5S2201000_39.invoke$0(kotlin.jvm.internal.ALambdaS5S2201000_39, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S2201000_39(String str, JSONObject jSONObject, Long l, int i, String str2, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.l2 = jSONObject;
        this.l3 = l;
        this.i4 = i;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S2201000_39(CommentReplyListView commentReplyListView, String str, String str2, ReplyInfo replyInfo, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l3 = commentReplyListView;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = replyInfo;
        this.i4 = i;
    }
}
