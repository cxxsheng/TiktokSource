package kotlin.jvm.internal;

import X.AnonymousClass1177;
import X.C0G5C;
import X.C0G5H;
import X.C10W2;
import X.C19300410Vz;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes33.dex */
public class ALambdaS50S0301000_38 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS50S0301000_38 aLambdaS50S0301000_38, Object obj) {
        String str;
        String enterFrom;
        C10W2 build = (C10W2) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        int i = aLambdaS50S0301000_38.i3;
        build.LIZ = i;
        if (i == 0) {
            str = "friends_list";
        } else {
            str = "others_homepage";
        }
        build.LIZIZ = str;
        C19300410Vz c19300410Vz = (C19300410Vz) aLambdaS50S0301000_38.l2;
        if (c19300410Vz.d != 3 || (enterFrom = c19300410Vz.b.getEnterFrom()) == null) {
            enterFrom = "";
        }
        build.LIZJ = enterFrom;
        build.LJII = (Fragment) aLambdaS50S0301000_38.l0;
        build.LJI = false;
        build.LJIIJ = (AnonymousClass1177) aLambdaS50S0301000_38.l1;
        build.LJIIIZ = new ALambdaS922S0100000_38((C19300410Vz) aLambdaS50S0301000_38.l2, 766);
        build.LJFF = !CloseFriendsRelationService.LIZIZ.LIZLLL();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x00b0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00af A[EDGE_INSN: B:128:0x00af->B:39:0x00af BREAK  A[LOOP:2: B:42:0x00b9->B:129:?]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c4  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS50S0301000_38 r16, java.lang.Object r17) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 599
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS50S0301000_38.invoke$1(kotlin.jvm.internal.ALambdaS50S0301000_38, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS50S0301000_38(C0G5C c0g5c, C0G5C c0g5c2, int i, C0G5H<User> c0g5h, C0G5H<User> c0g5h2) {
        super(1);
        this.$t = c0g5h2;
        this.l2 = c0g5c;
        this.i3 = c0g5c2;
        this.l1 = i;
        this.l0 = c0g5h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S0301000_38(int i, C19300410Vz c19300410Vz, Fragment fragment, AnonymousClass1177 anonymousClass1177, int i2) {
        super(1);
        this.$t = i2;
        this.i3 = i;
        this.l2 = c19300410Vz;
        this.l0 = fragment;
        this.l1 = anonymousClass1177;
    }
}
