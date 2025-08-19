package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS0S1000001_18 extends Lambda implements Function1 {
    public final int $t;
    public float f1;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1000001_18 aLambdaS0S1000001_18, Object obj) {
        PublishCallback invokeCallback = (PublishCallback) obj;
        Intrinsics.checkNotNullParameter(invokeCallback, "$this$invokeCallback");
        invokeCallback.onStageUpdateV2(aLambdaS0S1000001_18.s0, aLambdaS0S1000001_18.f1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1000001_18 aLambdaS0S1000001_18, Object obj) {
        PublishCallback invokeCallback = (PublishCallback) obj;
        Intrinsics.checkNotNullParameter(invokeCallback, "$this$invokeCallback");
        invokeCallback.onStageUpdateV2(aLambdaS0S1000001_18.s0, aLambdaS0S1000001_18.f1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1000001_18(String str, float f, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.f1 = f;
    }
}
