package kotlin.jvm.internal;

import android.os.Bundle;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.session.CommentSession;
import kotlin.jvm.functions.Function0;

/* loaded from: classes18.dex */
public class ALambdaS119S1000000_24 extends Lambda implements Function0 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS119S1000000_24 aLambdaS119S1000000_24) {
        return new CommentSession(aLambdaS119S1000000_24.s0);
    }

    public static final Object invoke$1(ALambdaS119S1000000_24 aLambdaS119S1000000_24) {
        Bundle bundle = new Bundle();
        bundle.putString("trigger_from", aLambdaS119S1000000_24.s0);
        return bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S1000000_24(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
