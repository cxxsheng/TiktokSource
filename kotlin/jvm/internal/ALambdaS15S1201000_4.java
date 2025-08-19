package kotlin.jvm.internal;

import X.AnonymousClass0905;
import X.C16EO;
import X.InterfaceC2300608t7;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.resolution.LandscapeResolutionFragment;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.resolution.LandscapeResolutionFragment$adapter$1;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes45.dex */
public class ALambdaS15S1201000_4 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS15S1201000_4 aLambdaS15S1201000_4, Object obj) {
        ((Boolean) obj).booleanValue();
        LandscapeResolutionFragment$adapter$1 landscapeResolutionFragment$adapter$1 = (LandscapeResolutionFragment$adapter$1) aLambdaS15S1201000_4.l1;
        int i = aLambdaS15S1201000_4.i3;
        int i2 = landscapeResolutionFragment$adapter$1.b;
        landscapeResolutionFragment$adapter$1.b = i;
        landscapeResolutionFragment$adapter$1.notifyItemChanged(i2);
        landscapeResolutionFragment$adapter$1.notifyItemChanged(landscapeResolutionFragment$adapter$1.b);
        InterfaceC2300608t7 interfaceC2300608t7 = (InterfaceC2300608t7) ((LandscapeResolutionFragment) aLambdaS15S1201000_4.l2).c;
        if (interfaceC2300608t7 != null) {
            interfaceC2300608t7.LIZ(aLambdaS15S1201000_4.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS15S1201000_4 aLambdaS15S1201000_4, Object obj) throws JSONException {
        String aid;
        User author;
        AnonymousClass0905 mobAsync = (AnonymousClass0905) obj;
        Intrinsics.checkNotNullParameter(mobAsync, "$this$mobAsync");
        mobAsync.LIZIZ("enter_from", aLambdaS15S1201000_4.s0);
        mobAsync.LIZIZ("enter_method", "slide");
        Aweme aweme = (Aweme) aLambdaS15S1201000_4.l1;
        String uid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        mobAsync.LIZIZ("group_id", aid);
        Aweme aweme2 = (Aweme) aLambdaS15S1201000_4.l1;
        if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
            uid = author.getUid();
        }
        mobAsync.LIZIZ("author_id", uid);
        mobAsync.LIZIZ("log_pb", C16EO.LJJIIZ(aLambdaS15S1201000_4.i3, (Aweme) aLambdaS15S1201000_4.l1));
        mobAsync.LIZIZ("status", "half-transparent");
        Function1 function1 = (Function1) aLambdaS15S1201000_4.l2;
        if (function1 != null) {
            function1.invoke(mobAsync);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S1201000_4(LandscapeResolutionFragment$adapter$1 landscapeResolutionFragment$adapter$1, int i, LandscapeResolutionFragment landscapeResolutionFragment, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = landscapeResolutionFragment$adapter$1;
        this.i3 = i;
        this.l2 = landscapeResolutionFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS15S1201000_4(String str, String str2, Aweme aweme, int i, Function1<? super AnonymousClass0905, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l1 = str2;
        this.i3 = aweme;
        this.l2 = i;
    }
}
