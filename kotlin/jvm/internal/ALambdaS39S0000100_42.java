package kotlin.jvm.internal;

import bytedance.io.BdMediaItem;
import kotlin.jvm.functions.Function1;

/* loaded from: classes38.dex */
public class ALambdaS39S0000100_42 extends Lambda implements Function1 {
    public final int $t;
    public long j0;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S0000100_42(long j, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS39S0000100_42 aLambdaS39S0000100_42, Object obj) {
        boolean z;
        if (((BdMediaItem) obj).f5104m < aLambdaS39S0000100_42.j0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS39S0000100_42 aLambdaS39S0000100_42, Object obj) {
        boolean z;
        if (((BdMediaItem) obj).f5104m < aLambdaS39S0000100_42.j0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS39S0000100_42 aLambdaS39S0000100_42, Object obj) {
        boolean z;
        if (((BdMediaItem) obj).f5104m < aLambdaS39S0000100_42.j0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS39S0000100_42 aLambdaS39S0000100_42, Object obj) {
        boolean z;
        if (((BdMediaItem) obj).f5104m < aLambdaS39S0000100_42.j0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
