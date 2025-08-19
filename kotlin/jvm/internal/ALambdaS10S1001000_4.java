package kotlin.jvm.internal;

import X.C1849560y7b;
import X.C23641098a;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.service.contact.IMUserColumnsV2;
import com.ss.android.ugc.aweme.im.service.contact.IMUserWriteParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes45.dex */
public class ALambdaS10S1001000_4 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS10S1001000_4 aLambdaS10S1001000_4, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS10S1001000_4 aLambdaS10S1001000_4, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S1001000_4 aLambdaS10S1001000_4, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            iMUser.setUserNotSee(aLambdaS10S1001000_4.i1);
            IMUserRepository.LJJJJIZL("IMUserRepository", aLambdaS10S1001000_4.s0, null, null, CollectionsKt__CollectionsKt.mutableListOf(iMUser));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS10S1001000_4 aLambdaS10S1001000_4, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            iMUser.setUserNotSee(aLambdaS10S1001000_4.i1);
            IMUserRepository.LJJJJIZL("IMUserRepository", aLambdaS10S1001000_4.s0, null, null, CollectionsKt__CollectionsKt.mutableListOf(iMUser));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S1001000_4 aLambdaS10S1001000_4, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            iMUser.setUserNotSee(aLambdaS10S1001000_4.i1);
            IMUserRepository iMUserRepository = IMUserRepository.LIZ;
            C23641098a c23641098a = new C23641098a(CollectionsKt__CollectionsKt.mutableListOf(iMUser));
            c23641098a.LIZIZ = new IMUserWriteParam("not_see_change", CollectionsKt__CollectionsJVMKt.listOf(IMUserColumnsV2.NOT_SEE), "request");
            c23641098a.LIZJ = "IMUserRepository-updateIMUserUserNotSee";
            c23641098a.LIZLLL = aLambdaS10S1001000_4.s0;
            C1849560y7b c1849560y7bLIZ = c23641098a.LIZ();
            iMUserRepository.getClass();
            IMUserRepository.LJJJJI(c1849560y7bLIZ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1001000_4(int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1001000_4(String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.i1 = i;
    }
}
