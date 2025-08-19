package kotlin.jvm.internal;

import X.C952780anB;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import kotlin.jvm.functions.Function1;

/* loaded from: classes16.dex */
public class ALambdaS73S1000000_22 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS73S1000000_22 aLambdaS73S1000000_22, Object obj) {
        return aLambdaS73S1000000_22.s0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS73S1000000_22(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS73S1000000_22 aLambdaS73S1000000_22, Object obj) {
        String str = aLambdaS73S1000000_22.s0;
        Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS73S1000000_22 aLambdaS73S1000000_22, Object obj) {
        String title = (String) obj;
        Intrinsics.checkNotNullParameter(title, "title");
        return aLambdaS73S1000000_22.s0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS73S1000000_22 aLambdaS73S1000000_22, Object obj) {
        String t2 = (String) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        return aLambdaS73S1000000_22.s0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS73S1000000_22 aLambdaS73S1000000_22, Object obj) {
        C952780anB it = (C952780anB) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ(aLambdaS73S1000000_22.s0);
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS73S1000000_22 aLambdaS73S1000000_22, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return LiveSeiUtil.INSTANCE.getRawSeiJsonObject(aLambdaS73S1000000_22.s0).optJSONObject("heart_beat");
    }
}
