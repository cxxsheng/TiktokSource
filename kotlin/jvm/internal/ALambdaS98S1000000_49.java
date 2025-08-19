package kotlin.jvm.internal;

import X.C1E0T;
import X.C2283011EHo;
import X.C2297731Eq0;
import X.InterfaceC2279481E3z;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import io.noties.markwon.image.AsyncDrawable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes46.dex */
public class ALambdaS98S1000000_49 extends Lambda implements Function1 {
    public final int $t;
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
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S1000000_49(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS98S1000000_49 aLambdaS98S1000000_49, Object obj) {
        C1E0T setState = (C1E0T) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1E0T.LIZ(setState, aLambdaS98S1000000_49.s0, false, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS98S1000000_49 aLambdaS98S1000000_49, Object obj) {
        C1E0T setState = (C1E0T) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1E0T.LIZ(setState, aLambdaS98S1000000_49.s0, false, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS98S1000000_49 aLambdaS98S1000000_49, Object obj) {
        InterfaceC2279481E3z listener = (InterfaceC2279481E3z) obj;
        Intrinsics.checkNotNullParameter(listener, "listener");
        listener.Ag(aLambdaS98S1000000_49.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS98S1000000_49 aLambdaS98S1000000_49, Object obj) {
        EventJsonBuilder it = (EventJsonBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.addValuePair("errorMsg", aLambdaS98S1000000_49.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS98S1000000_49 aLambdaS98S1000000_49, Object obj) {
        EventJsonBuilder it = (EventJsonBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.addValuePair("errorMsg", aLambdaS98S1000000_49.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS98S1000000_49 aLambdaS98S1000000_49, Object obj) {
        C2283011EHo it = (C2283011EHo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZJ = Long.parseLong(aLambdaS98S1000000_49.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS98S1000000_49 aLambdaS98S1000000_49, Object obj) {
        boolean z;
        AsyncDrawable it = (AsyncDrawable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getDestination(), aLambdaS98S1000000_49.s0) && Intrinsics.areEqual(it.getClass(), C2297731Eq0.class)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
