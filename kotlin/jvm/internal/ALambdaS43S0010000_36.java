package kotlin.jvm.internal;

import X.C1857860yKz;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public class ALambdaS43S0010000_36 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S0010000_36(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS43S0010000_36 aLambdaS43S0010000_36, Object obj) {
        C1857860yKz setState = (C1857860yKz) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1857860yKz.LIZIZ(setState, false, !aLambdaS43S0010000_36.z0, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS43S0010000_36 aLambdaS43S0010000_36, Object obj) {
        IMUser iMUser;
        String initialLetter;
        IMContact contact = (IMContact) obj;
        Intrinsics.checkNotNullParameter(contact, "contact");
        if (!aLambdaS43S0010000_36.z0 || !(contact instanceof IMUser) || (iMUser = (IMUser) contact) == null || (initialLetter = iMUser.getInitialLetter()) == null) {
            return "";
        }
        return initialLetter;
    }
}
