package kotlin.jvm.internal;

import X.C194776112d;
import X.C194777112e;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.SearchUserList;
import com.ss.android.ugc.aweme.friends.viewmodel.FamiliarFriendSearchViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes33.dex */
public class ALambdaS34S0310000_38 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS34S0310000_38 aLambdaS34S0310000_38, Object obj) {
        FamiliarFriendSearchViewModel familiarFriendSearchViewModel = (FamiliarFriendSearchViewModel) aLambdaS34S0310000_38.l2;
        C194776112d.LJ(familiarFriendSearchViewModel.c, new ALambdaS34S0310000_38((Pair) obj, (Pair<? extends SearchUserList, ? extends List<? extends IMUser>>) aLambdaS34S0310000_38.z3, (boolean) familiarFriendSearchViewModel, (FamiliarFriendSearchViewModel) aLambdaS34S0310000_38.l0, (List<? extends IMUser>) 0));
        C194776112d.LJ(((FamiliarFriendSearchViewModel) aLambdaS34S0310000_38.l2).d, new ALambdaS922S0100000_38((C194777112e) aLambdaS34S0310000_38.l1, 520));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS34S0310000_38 aLambdaS34S0310000_38, Object obj) {
        boolean z;
        C194777112e reduce = (C194777112e) obj;
        Intrinsics.checkNotNullParameter(reduce, "$this$reduce");
        if (((SearchUserList) ((Pair) aLambdaS34S0310000_38.l0).getFirst()).hasMore() && (!((Collection) ((Pair) aLambdaS34S0310000_38.l0).getSecond()).isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        if (z != ((SearchUserList) ((Pair) aLambdaS34S0310000_38.l0).getFirst()).hasMore()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("searchFromNet, finish, hasMore modify ");
            sb.append(((SearchUserList) ((Pair) aLambdaS34S0310000_38.l0).getFirst()).hasMore());
            sb.append("-> ");
            sb.append(z);
            RelationLog.i("familiar_friends_search", StringBuilderCache.release(sb));
        }
        long cursor = ((SearchUserList) ((Pair) aLambdaS34S0310000_38.l0).getFirst()).getCursor();
        boolean z2 = aLambdaS34S0310000_38.z3;
        FamiliarFriendSearchViewModel familiarFriendSearchViewModel = (FamiliarFriendSearchViewModel) aLambdaS34S0310000_38.l2;
        List list = (List) aLambdaS34S0310000_38.l1;
        List list2 = (List) ((Pair) aLambdaS34S0310000_38.l0).getSecond();
        familiarFriendSearchViewModel.getClass();
        return C194777112e.LIZ(reduce, null, cursor, z, true, z2, false, true, false, false, null, FamiliarFriendSearchViewModel.al1(list, list2), 897);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS34S0310000_38(FamiliarFriendSearchViewModel familiarFriendSearchViewModel, FamiliarFriendSearchViewModel familiarFriendSearchViewModel2, boolean z, List<? extends IMUser> list, C194777112e c194777112e) {
        super(1);
        this.$t = c194777112e;
        this.l2 = familiarFriendSearchViewModel;
        this.z3 = familiarFriendSearchViewModel2;
        this.l0 = z;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS34S0310000_38(Pair pair, Pair<? extends SearchUserList, ? extends List<? extends IMUser>> pair2, boolean z, FamiliarFriendSearchViewModel familiarFriendSearchViewModel, List<? extends IMUser> list) {
        super(1);
        this.$t = list;
        this.l0 = pair;
        this.z3 = pair2;
        this.l2 = z;
        this.l1 = familiarFriendSearchViewModel;
    }
}
