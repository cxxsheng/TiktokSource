package kotlin.jvm.internal;

import X.C10V3;
import X.C10V5;
import X.C10V6;
import X.C112Y;
import X.C194774112b;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.friends.adapter.FriendList;
import com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.ObservableEmitter;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes33.dex */
public class ALambdaS5S0501000_38 extends Lambda implements Function1 {
    public final int $t;
    public int i5;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S0501000_38 aLambdaS5S0501000_38, Object obj) {
        Integer num = (Integer) obj;
        C10V5 c10v5 = (C10V5) aLambdaS5S0501000_38.l4;
        LightenImageRequestBuilder lightenImageRequestBuilder = (LightenImageRequestBuilder) aLambdaS5S0501000_38.l0;
        User user = (User) aLambdaS5S0501000_38.l3;
        C10V6 c10v6 = (C10V6) aLambdaS5S0501000_38.l2;
        int i = aLambdaS5S0501000_38.i5;
        Function2 function2 = (Function2) aLambdaS5S0501000_38.l1;
        if (lightenImageRequestBuilder != null) {
            lightenImageRequestBuilder.into(c10v5.LIZ);
            lightenImageRequestBuilder.display(new C10V3(user, c10v6, i, num, function2, c10v5));
        } else {
            c10v5.getClass();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS5S0501000_38 aLambdaS5S0501000_38, Object obj) {
        C10V5 c10v5 = (C10V5) aLambdaS5S0501000_38.l4;
        LightenImageRequestBuilder lightenImageRequestBuilder = (LightenImageRequestBuilder) aLambdaS5S0501000_38.l0;
        User user = (User) aLambdaS5S0501000_38.l3;
        C10V6 c10v6 = (C10V6) aLambdaS5S0501000_38.l2;
        int i = aLambdaS5S0501000_38.i5;
        Function2 function2 = (Function2) aLambdaS5S0501000_38.l1;
        if (lightenImageRequestBuilder != null) {
            lightenImageRequestBuilder.into(c10v5.LIZ);
            lightenImageRequestBuilder.display(new C10V3(user, c10v6, i, null, function2, c10v5));
        } else {
            c10v5.getClass();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS5S0501000_38 r21, java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 722
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS5S0501000_38.invoke$0(kotlin.jvm.internal.ALambdaS5S0501000_38, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS5S0501000_38(C10V5 c10v5, C10V5 c10v52, LightenImageRequestBuilder lightenImageRequestBuilder, User user, C10V6 c10v6, int i, Function2<? super Boolean, ? super String, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l4 = c10v5;
        this.l0 = c10v52;
        this.l3 = lightenImageRequestBuilder;
        this.l2 = user;
        this.i5 = c10v6;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS5S0501000_38(RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel, RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel2, C112Y c112y, List<? extends User> list, Pair<? extends List<? extends FriendList>, C194774112b> pair, int i, ObservableEmitter<Pair<List<FriendList>, C194774112b>> observableEmitter) {
        super(1);
        this.$t = observableEmitter;
        this.l4 = rawFamiliarFriendsViewModel;
        this.l2 = rawFamiliarFriendsViewModel2;
        this.l3 = c112y;
        this.l1 = list;
        this.i5 = pair;
        this.l0 = i;
    }
}
