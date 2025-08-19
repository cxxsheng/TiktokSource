package kotlin.jvm.internal;

import X.C16ET;
import X.C1726060uuP;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes24.dex */
public class ALambdaS124S1000000_29 extends Lambda implements Function0 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return this.s0;
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS124S1000000_29 aLambdaS124S1000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS124S1000000_29 aLambdaS124S1000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS124S1000000_29 aLambdaS124S1000000_29) {
        return Keva.getRepo(aLambdaS124S1000000_29.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS124S1000000_29 aLambdaS124S1000000_29) {
        return Keva.getRepo(aLambdaS124S1000000_29.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS124S1000000_29 aLambdaS124S1000000_29) {
        return Keva.getRepo(aLambdaS124S1000000_29.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS124S1000000_29 aLambdaS124S1000000_29) {
        return Keva.getRepo(aLambdaS124S1000000_29.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS124S1000000_29 aLambdaS124S1000000_29) {
        return Keva.getRepo(aLambdaS124S1000000_29.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS124S1000000_29 aLambdaS124S1000000_29) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fragment: ");
        sb.append(aLambdaS124S1000000_29.s0);
        sb.append(" disableUserVisibleHint");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS124S1000000_29 aLambdaS124S1000000_29) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("page: ");
        sb.append(aLambdaS124S1000000_29.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS124S1000000_29 aLambdaS124S1000000_29) {
        IMModuleTag iMModuleTag = IMModuleTag.STREAK_REMIND_PUSH;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("push点击schema");
        sb.append(aLambdaS124S1000000_29.s0);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C16ET c16etLIZ = C1726060uuP.LIZ(aLambdaS124S1000000_29.s0, "top_window");
        c16etLIZ.LJFF = "smart_router";
        c16etLIZ.LIZIZ();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS124S1000000_29(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
