package kotlin.jvm.internal;

import X.C03B7;
import X.C1074280dx9;
import com.ss.android.ugc.aweme.comment.service.embed.CommentEmbedPostManager;
import com.ss.android.ugc.aweme.comment.service.embed.DefaultCommentEmbedInputController;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixItemInteractListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes18.dex */
public class ALambdaS92S1300000_24 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS92S1300000_24 aLambdaS92S1300000_24) {
        ((DefaultCommentEmbedInputController) ((CommentEmbedPostManager) aLambdaS92S1300000_24.l3).LJI.getValue()).LJFF = null;
        ((DefaultCommentEmbedInputController) ((CommentEmbedPostManager) aLambdaS92S1300000_24.l3).LJI.getValue()).LIZ(aLambdaS92S1300000_24.s0, (User) aLambdaS92S1300000_24.l2, (CommentMobParameters) aLambdaS92S1300000_24.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS92S1300000_24 aLambdaS92S1300000_24) {
        ((C03B7) aLambdaS92S1300000_24.l2).LIZJ(((MixItemInteractListener) aLambdaS92S1300000_24.l3).LJJII((Aweme) aLambdaS92S1300000_24.l1, MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from_second", aLambdaS92S1300000_24.s0), TuplesKt.to("is_fullscreen", "0")), AFLambdaS377S0000000_19.get$arr$(306)), "search_params", false, "default");
        C1074280dx9.LIZ((C03B7) aLambdaS92S1300000_24.l2, ((MixItemInteractListener) aLambdaS92S1300000_24.l3).getContext(), ((MixItemInteractListener) aLambdaS92S1300000_24.l3).LJJIII());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS92S1300000_24(CommentEmbedPostManager commentEmbedPostManager, String str, User user, CommentMobParameters commentMobParameters, int i) {
        super(0);
        this.$t = i;
        this.l3 = commentEmbedPostManager;
        this.s0 = str;
        this.l2 = user;
        this.l1 = commentMobParameters;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS92S1300000_24(MixItemInteractListener mixItemInteractListener, Aweme aweme, String str, C03B7 c03b7, int i) {
        super(0);
        this.$t = i;
        this.l3 = mixItemInteractListener;
        this.l1 = aweme;
        this.s0 = str;
        this.l2 = c03b7;
    }
}
